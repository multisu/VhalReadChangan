package my.changan.vhalread;

import android.Manifest;
import android.app.Activity;
import android.car.hardware.CarPropertyConfig;
import android.car.hardware.CarPropertyValue;
import android.car.hardware.property.CarPropertyEvent;
import android.car.hardware.property.ICarProperty;
import android.car.hardware.property.ICarPropertyEventListener;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * VhalRead: считывает при старте ВСЕ ID из VHAL_REESTR_DS_DESC.md (773 шт.),
 * отображает таблицу «ID (dec) | ID (hex) | Имя/токен | описание | значение»,
 * даёт поиск/фильтр, слушает изменения (registerListener 0.0) и пишет всё в лог
 * с экспортом в Download (с runtime-запросом разрешения).
 *
 * Версия 2 (по итогам первого лога 25.12.2026):
 *  - getPropertyList() -> CarPropertyConfig: чтение по реальным area из
 *    конфига (раньше area 0/GLOBAL давали null для зонных свойств);
 *  - fmt() форматирует любые массивы (Integer[] и т.п.) по содержимому
 *    (раньше печаталось [Ljava.lang.Integer;@hash -> ложные CHANGE);
 *  - события: первое событие по паре id|area после registerListener пишется
 *    как INIT (InitData), одинаковые подряд значения отбрасываются;
 *  - null/только-запись считаются «нет значения» отдельно от успешных чтений;
 *  - шумовой канал 695219273 (ID_MCU_MSG_MCU_TO_SOC, ~25 соб/с) по умолчанию
 *    не логируется и не обновляет UI (чекбокс «шум MCU»).
 */
public class MainActivity extends Activity {

    private static final int REQ_STORAGE = 71;
    private static final String SVC_PROPERTY = "property";
    private static final int AREA_GLOBAL = 16777216; // 0x1000000
    private static final int NOISE_MCU_ID = 695219273; // ID_MCU_MSG_MCU_TO_SOC

    private VhalLog mLog;
    private CarConnector mCar = new CarConnector();
    private volatile ICarProperty mProp;

    private final List<VhalIds.Entry> mAll = VhalIds.ALL;
    private final List<VhalIds.Entry> mShown = new ArrayList<>();
    private final List<String> mValueText = new ArrayList<>();
    private final Map<Integer, Integer> mIdIndex = new HashMap<>();

    // id -> CarPropertyConfig (из getPropertyList)
    private final Map<Integer, CarPropertyConfig> mConfigs = new HashMap<>();
    // id -> (area -> последнее отформатированное значение)
    private final Map<Integer, TreeMap<Integer, String>> mAreaValues = new HashMap<>();
    // "id|area" -> последнее значение (база для сравнения событий)
    private final Map<String, String> mBaseline = new ConcurrentHashMap<>();
    // "id|area", для которых уже пришло первое событие после registerListener
    private final Set<String> mSeenEvent =
            Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());

    private EditText mSearch;
    private TextView mStatus;
    private RowAdapter mAdapter;
    private TextView mCounter;
    private CheckBox mNoise;
    private volatile boolean mLogNoise;

    private volatile boolean mListening;
    private ICarPropertyEventListener mListener;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        mLog = VhalLog.get(this);
        buildUi();
        mLog.line("SYSTEM", "startup: " + mAll.size()
                + " ID в реестре (v2: area из конфигов, INIT/EVENT, без шума MCU)");
        new Thread(this::readAll, "vhal-read").start();
    }

    // ==================== UI ====================

    private void buildUi() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 16, 16, 16);

        mStatus = tv("Подключение к Car…", 14, Color.DKGRAY);
        root.addView(mStatus);

        LinearLayout btns = row();
        btns.addView(button("CONNECT", v -> connect()));
        btns.addView(button("READ все", v -> new Thread(this::readAll, "vhal-read").start()));
        btns.addView(button("Слушать изменения", v -> toggleListen()));
        btns.addView(button("Сохранить лог в Download", v -> saveLog()));
        root.addView(btns);

        LinearLayout optRow = row();
        mNoise = new CheckBox(this);
        mNoise.setText("логировать шум MCU 695219273 (много событий)");
        mNoise.setTextSize(12);
        mNoise.setChecked(false);
        mNoise.setOnCheckedChangeListener((b, checked) -> mLogNoise = checked);
        optRow.addView(mNoise);
        root.addView(optRow);

        LinearLayout filterRow = row();
        mSearch = new EditText(this);
        mSearch.setHint("Поиск: ID / токен / описание / значение");
        mSearch.setSingleLine(true);
        mSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) { applyFilter(); }
        });
        filterRow.addView(mSearch, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        mCounter = tv(mAll.size() + " / " + mAll.size(), 13, Color.GRAY);
        filterRow.addView(mCounter);
        root.addView(filterRow);

        ListView list = new ListView(this);
        mAdapter = new RowAdapter();
        list.setAdapter(mAdapter);
        list.setDividerHeight(1);
        root.addView(list, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                0, 1f));

        setContentView(root);
        mShown.addAll(mAll);
        for (int i = 0; i < mAll.size(); i++) {
            mValueText.add("—");
            mIdIndex.put(mAll.get(i).id, i);
        }
    }

    private void connect() {
        new Thread(() -> {
            boolean ok = mCar.connect(this, 5000);
            mLog.line("CONNECT", ok ? "car=ok" : "car FAIL: " + mCar.getLastError());
            if (ok) {
                try {
                    mProp = mCar.vhal(SVC_PROPERTY);
                } catch (Exception e) {
                    mLog.line("ERROR", "vhal(property): " + e);
                }
            }
            final boolean fok = ok && mProp != null;
            runOnUiThread(() -> mStatus.setText(fok
                    ? "Car подключён. Готово к чтению."
                    : "ОШИБКА подключения: " + mCar.getLastError()));
        }, "connect").start();
    }

    private boolean ensureConnected() {
        if (mProp != null) return true;
        if (!mCar.isConnected()) {
            new Thread(() -> {
                boolean ok = mCar.connect(this, 5000);
                mLog.line("CONNECT", ok ? "car=ok" : "car FAIL: " + mCar.getLastError());
                if (ok) {
                    try {
                        mProp = mCar.vhal(SVC_PROPERTY);
                    } catch (Exception e) {
                        mLog.line("ERROR", "vhal(property): " + e);
                    }
                }
            }, "connect").start();
        }
        for (int i = 0; i < 60 && mProp == null; i++) {
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
        return mProp != null;
    }

    /** getPropertyList(): конфиги с access и списком area. */
    private void loadConfigs() {
        if (!mConfigs.isEmpty()) return;
        try {
            List<CarPropertyConfig> list = mProp.getPropertyList();
            if (list == null) {
                mLog.line("CONFIG", "getPropertyList() вернул null");
                return;
            }
            for (CarPropertyConfig c : list) {
                mConfigs.put(c.getPropertyId(), c);
            }
            mLog.line("CONFIG", "getPropertyList(): " + list.size() + " конфигов");
            for (VhalIds.Entry e : mAll) {
                CarPropertyConfig c = mConfigs.get(e.id);
                if (c == null) continue;
                Class<?> t = c.getPropertyType();
                int[] areas = c.getAreaIds();
                mLog.line("CONFIG", String.format(
                        "id=%d (0x%08X) %s type=%s access=%d global=%s areaType=%d areas=%s",
                        e.id, e.id, e.token, t == null ? "?" : t.getSimpleName(),
                        c.getAccess(), c.isGlobalProperty(), c.getAreaType(),
                        java.util.Arrays.toString(areas)));
            }
        } catch (Throwable t) {
            mLog.line("ERROR", "getPropertyList: " + t);
        }
    }

    /**
     * Чтение всех ID: для зонных — по area из CarPropertyConfig,
     * глобальные — area 0 (fallback GLOBAL), без конфига — 0/GLOBAL.
     */
    private void readAll() {
        if (!ensureConnected()) {
            runOnUiThread(() -> mStatus.setText("Нет VHAL-биндера — проверьте CONNECT"));
            return;
        }
        loadConfigs();
        int ok = 0, fail = 0, none = 0;
        for (VhalIds.Entry e : mAll) {
            TreeMap<Integer, String> areas = new TreeMap<>();
            String val = null;
            String note = null;
            boolean hadError = false;
            boolean hadValue = false;
            List<String> errs = new ArrayList<>();
            try {
                CarPropertyConfig cfg = mConfigs.get(e.id);
                if (cfg != null && (cfg.getAccess() & 1) == 0) {
                    note = "только запись (access=" + cfg.getAccess() + ")";
                    val = note;
                } else if (cfg != null) {
                    boolean global = cfg.isGlobalProperty();
                    int[] aids;
                    if (global) {
                        aids = new int[]{0};
                    } else {
                        aids = cfg.getAreaIds();
                        if (aids == null || aids.length == 0) aids = new int[]{0};
                    }
                    for (int a : aids) {
                        try {
                            CarPropertyValue<?> v = mProp.getProperty(e.id, a);
                            if (v == null && global && a == 0) {
                                v = mProp.getProperty(e.id, AREA_GLOBAL);
                            }
                            if (v == null) {
                                areas.put(a, "null");
                            } else {
                                areas.put(a, fmt(v.getValue()));
                                hadValue = true;
                            }
                        } catch (Throwable t) {
                            areas.put(a, "ошибка");
                            hadError = true;
                            errs.add("area " + a + ": " + t.getMessage());
                        }
                    }
                    val = renderAreas(areas);
                } else {
                    // конфига нет (или нет прав на чтение) — старая схема
                    CarPropertyValue<?> v = mProp.getProperty(e.id, 0);
                    if (v == null) v = mProp.getProperty(e.id, AREA_GLOBAL);
                    if (v != null) {
                        hadValue = true;
                        val = fmt(v.getValue());
                    } else {
                        val = "null";
                    }
                }
            } catch (Throwable t) {
                hadError = true;
                errs.add(String.valueOf(t.getMessage()));
            }

            synchronized (mAreaValues) {
                TreeMap<Integer, String> old = mAreaValues.get(e.id);
                if (old == null) {
                    mAreaValues.put(e.id, areas);
                } else if (!areas.isEmpty()) {
                    old.putAll(areas);
                }
                if (!hadError) {
                    for (Map.Entry<Integer, String> ae : areas.entrySet()) {
                        if (!"ошибка".equals(ae.getValue())) {
                            mBaseline.put(e.id + "|" + ae.getKey(), ae.getValue());
                        }
                    }
                }
            }

            if (hadError) {
                fail++;
                mLog.readFail(e.group, e.token, e.id, String.join("; ", errs));
            } else if (hadValue) {
                ok++;
                mLog.readOk(e.group, e.token, e.id, val);
            } else {
                none++;
                mLog.readNone(e.group, e.token, e.id,
                        note != null ? note : "все area вернули null");
            }

            final int idx = mIdIndex.get(e.id);
            final String fv = hadError ? "ОШИБКА" : val;
            runOnUiThread(() -> {
                mValueText.set(idx, fv);
                mAdapter.notifyDataSetChanged();
            });
        }
        final int fok = ok, ffail = fail, fnone = none;
        runOnUiThread(() -> mStatus.setText("Прочитано: " + fok + " со значением, "
                + fnone + " без значения, " + ffail + " ошибок"));
        mLog.line("READ", "итог: значение=" + fok + " нет_значения=" + fnone
                + " ошибок=" + ffail + " конфигов=" + mConfigs.size());
    }

    private static String renderAreas(TreeMap<Integer, String> areas) {
        if (areas == null || areas.isEmpty()) return "null";
        if (areas.size() == 1) return areas.firstEntry().getValue();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer, String> ae : areas.entrySet()) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("a").append(ae.getKey()).append("=").append(ae.getValue());
        }
        return sb.toString();
    }

    private void toggleListen() {
        if (!ensureConnected()) {
            Toast.makeText(this, "Нет VHAL-биндера — нажмите CONNECT", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!mListening) {
            mSeenEvent.clear();
            mListener = new ICarPropertyEventListener.Stub() {
                @Override public void onEvent(List<CarPropertyEvent> events) {
                    if (events == null) return;
                    for (CarPropertyEvent event : events) {
                        if (event == null) continue;
                        try {
                            if (event.getEventType() != CarPropertyEvent.PROPERTY_EVENT_PROPERTY_CHANGE) continue;
                            CarPropertyValue<?> v = event.getCarPropertyValue();
                            if (v == null) continue;
                            int propId = v.getPropertyId();
                            if (propId == NOISE_MCU_ID && !mLogNoise) continue;
                            int area = v.getAreaId();
                            String val = fmt(v.getValue());
                            String key = propId + "|" + area;
                            String prev = mBaseline.put(key, val);

                            String rendered;
                            synchronized (mAreaValues) {
                                TreeMap<Integer, String> am = mAreaValues.get(propId);
                                if (am == null) {
                                    am = new TreeMap<>();
                                    mAreaValues.put(propId, am);
                                }
                                am.put(area, val);
                                rendered = renderAreas(am);
                            }
                            Integer idx = mIdIndex.get(propId);
                            if (idx != null && !val.equals(prev)) {
                                final int i = idx;
                                final String fr = rendered;
                                runOnUiThread(() -> {
                                    mValueText.set(i, fr);
                                    mAdapter.notifyDataSetChanged();
                                });
                            }

                            String token = tokenOf(propId);
                            if (mSeenEvent.add(key)) {
                                // InitData: первое событие по (id, area) после подписки
                                String extra = (prev != null && !prev.equals(val))
                                        ? " (при чтении было: " + prev + ")" : "";
                                mLog.line("INIT", String.format(
                                        "id=%d (0x%08X) %s area=%d value=%s%s",
                                        propId, propId, token, area, val, extra));
                                continue;
                            }
                            // одинаковые подряд значения не пишем
                            if (val.equals(prev)) continue;
                            mLog.line("EVENT", String.format(
                                    "id=%d (0x%08X) %s area=%d %s -> %s",
                                    propId, propId, token, area,
                                    prev == null ? "(нет)" : prev, val));
                        } catch (Throwable t) {
                            mLog.line("ERROR", "onEvent: " + t);
                        }
                    }
                }
            };
            int fail = 0;
            for (VhalIds.Entry e : mAll) {
                try {
                    mProp.registerListener(e.id, 0.0f, mListener);
                } catch (Throwable t) {
                    fail++;
                }
            }
            mListening = true;
            mLog.line("LISTEN", "registerListener на " + mAll.size() + " ID, ошибок=" + fail);
            Toast.makeText(this, "Слушаю " + mAll.size() + " ID", Toast.LENGTH_SHORT).show();
        } else {
            int fail = 0;
            for (VhalIds.Entry e : mAll) {
                try {
                    mProp.unregisterListener(e.id, mListener);
                } catch (Throwable t) {
                    fail++;
                }
            }
            mListening = false;
            mSeenEvent.clear();
            mLog.line("LISTEN", "unregisterListener, ошибок=" + fail);
        }
    }

    private String tokenOf(int id) {
        Integer i = mIdIndex.get(id);
        return i == null ? "?" : mAll.get(i).token;
    }

    private void saveLog() {
        if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    REQ_STORAGE);
            return;
        }
        doSaveLog();
    }

    private void doSaveLog() {
        new Thread(() -> {
            String path = mLog.exportToDownloads();
            runOnUiThread(() -> Toast.makeText(this,
                    path == null ? "ОШИБКА сохранения" : "Сохранено: " + path,
                    Toast.LENGTH_LONG).show());
        }, "save-log").start();
    }

    @Override
    public void onRequestPermissionsResult(int req, String[] perms, int[] results) {
        super.onRequestPermissionsResult(req, perms, results);
        if (req == REQ_STORAGE && results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED) {
            doSaveLog();
        } else {
            Toast.makeText(this, "Нет доступа к хранилищу", Toast.LENGTH_SHORT).show();
        }
    }

    // ==================== фильтр ====================

    private void applyFilter() {
        String q = mSearch.getText().toString().trim().toLowerCase();
        mShown.clear();
        for (int i = 0; i < mAll.size(); i++) {
            VhalIds.Entry e = mAll.get(i);
            if (q.isEmpty()
                    || String.valueOf(e.id).contains(q)
                    || String.format("0x%08X", e.id).toLowerCase().contains(q)
                    || e.token.toLowerCase().contains(q)
                    || e.desc.toLowerCase().contains(q)
                    || mValueText.get(i).toLowerCase().contains(q)) {
                mShown.add(e);
            }
        }
        mCounter.setText(mShown.size() + " / " + mAll.size());
        mAdapter.notifyDataSetChanged();
    }

    // ==================== адаптер ====================

    private class RowAdapter extends BaseAdapter {
        @Override public int getCount() { return mShown.size(); }
        @Override public VhalIds.Entry getItem(int p) { return mShown.get(p); }
        @Override public long getItemId(int p) { return p; }

        @Override
        public View getView(int pos, View convertView, ViewGroup parent) {
            VhalIds.Entry e = getItem(pos);
            LinearLayout ll = new LinearLayout(MainActivity.this);
            ll.setOrientation(LinearLayout.VERTICAL);
            ll.setPadding(8, 8, 8, 8);

            // строка 1: ID dec (hex) + токен
            LinearLayout l1 = row();
            TextView ids = tv("", 13, Color.BLACK);
            ids.setTypeface(Typeface.MONOSPACE);
            ids.setText(String.format("%10d  0x%08X", e.id, e.id));
            l1.addView(ids);
            TextView tok = tv(e.token, 13, 0xFF1565C0);
            tok.setTypeface(Typeface.DEFAULT_BOLD);
            l1.addView(tok, new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            ll.addView(l1);

            // строка 2: описание + значение
            LinearLayout l2 = row();
            TextView desc = tv(e.desc, 12, Color.DKGRAY);
            l2.addView(desc, new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            TextView val = tv(mValueText.get(mIdIndex.get(e.id)), 14, 0xFF2E7D32);
            val.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
            l2.addView(val);
            ll.addView(l2);

            return ll;
        }
    }

    // ==================== утилиты ====================

    /** Форматирование значения: byte[] — hex; любые массивы — [a, b, c]. */
    private static String fmt(Object o) {
        if (o == null) return "null";
        if (o instanceof byte[]) {
            byte[] b = (byte[]) o;
            StringBuilder sb = new StringBuilder(b.length * 2);
            for (byte x : b) sb.append(String.format("%02X", x));
            return sb.toString();
        }
        Class<?> cl = o.getClass();
        if (cl.isArray()) {
            int n = Array.getLength(o);
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < n; i++) {
                if (i > 0) sb.append(", ");
                sb.append(fmt(Array.get(o, i)));
            }
            return sb.append("]").toString();
        }
        if (o instanceof Float || o instanceof Double) {
            double d = ((Number) o).doubleValue();
            if (!Double.isNaN(d) && !Double.isInfinite(d)
                    && d == Math.floor(d) && Math.abs(d) < 1e12) {
                return String.valueOf((long) d);
            }
            return String.valueOf(o);
        }
        return String.valueOf(o);
    }

    private LinearLayout row() {
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.HORIZONTAL);
        ll.setGravity(Gravity.CENTER_VERTICAL);
        return ll;
    }

    private TextView tv(String s, int sp, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        return t;
    }

    private Button button(String s, View.OnClickListener l) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextSize(12);
        b.setAllCaps(false);
        b.setOnClickListener(l);
        return b;
    }
}
