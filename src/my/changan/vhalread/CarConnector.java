package my.changan.vhalread;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * Подключение к сервису автомобиля com.android.car (action "android.car.ICar")
 * и получение VHAL-биндеров по именам сервисов: hvac, cabin, property, instrument_panel.
 */
public class CarConnector {
    public interface StateListener {
        void onCarConnected(boolean connected, String detail);
    }

    private volatile android.car.ICar mCar;
    private final Map<String, android.car.hardware.property.ICarProperty> mVhal = new HashMap<>();
    // Латч пересоздаётся при каждом connect(): иначе после onServiceDisconnected
    // повторное подключение всегда возвращало true (латч уже был "съеден").
    private volatile CountDownLatch mLatch = new CountDownLatch(1);
    private volatile ServiceConnection mConn;
    private volatile String mLastError;
    private StateListener mListener;

    public void setStateListener(StateListener l) { mListener = l; }

    /** Привязка к сервису автомобиля. Возвращает true, если биндер получен. */
    public synchronized boolean connect(final Context ctx, long timeoutMs) {
        if (mCar != null) return true; // уже подключены
        Intent intent = new Intent("android.car.ICar");
        intent.setPackage("com.android.car");
        mLastError = null;
        mLatch = new CountDownLatch(1);
        boolean bound = false;
        try {
            ServiceConnection sc = new ServiceConnection() {
                @Override public void onServiceConnected(ComponentName name, IBinder service) {
                    try {
                        mCar = android.car.ICar.Stub.asInterface(service);
                        mLastError = null;
                        mLatch.countDown();
                        notifyState(true, "Car service connected");
                    } catch (Throwable t) {
                        mLastError = "asInterface: " + t;
                        notifyState(false, mLastError);
                    }
                }
                @Override public void onBindingDied(ComponentName name) {
                    mCar = null;
                    mVhal.clear();
                    notifyState(false, "bindingDied");
                }
                @Override public void onNullBinding(ComponentName name) {
                    mLastError = "null binding";
                    notifyState(false, mLastError);
                }
                @Override public void onServiceDisconnected(ComponentName name) {
                    mCar = null;
                    mVhal.clear();
                    notifyState(false, "serviceDisconnected");
                }
            };
            mConn = sc;
            bound = ctx.bindService(intent, sc, Context.BIND_AUTO_CREATE);
        } catch (SecurityException e) {
            mLastError = "bindService SecurityException: " + e;
            notifyState(false, mLastError);
            return false;
        }
        if (!bound) {
            mLastError = "bindService вернул false (сервис не найден или запрещён)";
            notifyState(false, mLastError);
            return false;
        }
        try {
            return mLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private void notifyState(boolean ok, String detail) {
        StateListener l = mListener;
        if (l != null) l.onCarConnected(ok, detail);
    }

    public boolean isConnected() {
        return mCar != null;
    }

    public String getLastError() {
        return mLastError;
    }

    /**
     * VHAL-биндер конкретного сервиса автомобиля.
     * @param service имя сервиса: "hvac", "cabin", "property", "instrument_panel"
     */
    public synchronized android.car.hardware.property.ICarProperty vhal(String service) throws RemoteException {
        if (mCar == null) {
            throw new IllegalStateException("Car не подключён");
        }
        android.car.hardware.property.ICarProperty p = mVhal.get(service);
        if (p == null) {
            IBinder b = mCar.getCarService(service);
            if (b == null) {
                throw new RemoteException("getCarService(\"" + service + "\") вернул null");
            }
            p = android.car.hardware.property.ICarProperty.Stub.asInterface(b);
            mVhal.put(service, p);
        }
        return p;
    }

    public void disconnect(Context ctx) {
        ServiceConnection sc = mConn;
        mConn = null;
        mCar = null;
        mVhal.clear();
        if (sc != null) {
            try {
                ctx.unbindService(sc);
            } catch (Throwable ignored) {}
        }
    }
}