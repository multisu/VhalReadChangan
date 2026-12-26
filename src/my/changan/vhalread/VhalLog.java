package my.changan.vhalread;

import android.content.Context;
import android.os.Environment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Логгер всех обращений к VHAL: чтения при старте, события, ошибки.
 * Экспорт в папку Download (с runtime-запросом WRITE_EXTERNAL_STORAGE).
 *
 * Статистика по каждому токену: [0] значение получено, [1] ошибка,
 * [2] нет значения (null / только запись).
 */
public class VhalLog {
    private static VhalLog sInstance;

    public static synchronized VhalLog get(Context ctx) {
        if (sInstance == null) {
            sInstance = new VhalLog(ctx.getApplicationContext());
        }
        return sInstance;
    }

    private final List<String> mLines = new ArrayList<>();
    // ключ "группа|токен" -> {значение, ошибка, нет значения}
    private final Map<String, int[]> mStats = new LinkedHashMap<>();
    // id -> последнее значение (только для CHANGE при повторном чтении)
    private final Map<Integer, String> mLastValues = new ConcurrentHashMap<>();
    private final SimpleDateFormat mFmt =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    private VhalLog(Context ctx) {
    }

    public synchronized void line(String tag, String msg) {
        String s = mFmt.format(new Date()) + " [" + tag + "] " + msg;
        mLines.add(s);
        android.util.Log.i("VhalRead", s);
    }

    /** Чтение, вернувшее непустое значение. */
    public synchronized void readOk(String group, String token, int id, String value) {
        bump(group + "|" + token, 0);
        String prev = mLastValues.put(id, value);
        if (prev != null && !prev.equals(value)) {
            line("CHANGE", String.format("id=%d (0x%08X) %s: %s -> %s",
                    id, id, token, prev, value));
        } else if (prev == null) {
            line("VALUE", String.format("id=%d (0x%08X) %s = %s", id, id, token, value));
        }
    }

    /** Чтение без значения: все area вернули null либо нет доступа на чтение. */
    public synchronized void readNone(String group, String token, int id, String detail) {
        bump(group + "|" + token, 2);
        line("NONE", String.format("id=%d (0x%08X) %s — нет значения (%s)",
                id, id, token, detail));
    }

    /** Ошибка чтения/подписки. */
    public synchronized void readFail(String group, String token, int id, String err) {
        bump(group + "|" + token, 1);
        line("ERROR", String.format("id=%d (0x%08X) %s: %s", id, id, token, err));
    }

    private void bump(String key, int idx) {
        int[] c = mStats.get(key);
        if (c == null) {
            c = new int[3];
            mStats.put(key, c);
        }
        c[idx]++;
    }

    public synchronized int lineCount() {
        return mLines.size();
    }

    public synchronized List<String> lines() {
        return new ArrayList<>(mLines);
    }

    public synchronized Set<Map.Entry<String, int[]>> stats() {
        return mStats.entrySet();
    }

    public int changeCount() {
        return mLastValues.size();
    }

    /**
     * Пишет весь лог в файл Download/vhalread_log_&lt;timestamp&gt;.txt.
     * Возвращает путь или null.
     */
    public String exportToDownloads() {
        File dir = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_DOWNLOADS);
        if (!dir.exists() && !dir.mkdirs()) {
            return null;
        }
        String name = "vhalread_log_" +
                new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".txt";
        File f = new File(dir, name);
        Writer w = null;
        try {
            w = new OutputStreamWriter(new FileOutputStream(f), "UTF-8");
            synchronized (this) {
                for (String s : mLines) {
                    w.write(s);
                    w.write('\n');
                }
                w.write("\n=== СТАТИСТИКА (ключ: значение/ошибка/нет значения) ===\n");
                for (Map.Entry<String, int[]> e : mStats.entrySet()) {
                    int[] c = e.getValue();
                    w.write(e.getKey() + ": " + c[0] + "/" + c[1] + "/" + c[2] + "\n");
                }
            }
            w.flush();
            return f.getAbsolutePath();
        } catch (IOException e) {
            line("ERROR", "export: " + e);
            return null;
        } finally {
            if (w != null) try { w.close(); } catch (IOException ignored) {}
        }
    }
}
