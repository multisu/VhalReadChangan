package android.car;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public interface ICar extends IInterface {

    public static abstract class Stub extends Binder implements ICar {
        private static final String DESCRIPTOR = "android.car.ICar";
        static final int TRANSACTION_getCarConnectionType = 3;
        static final int TRANSACTION_getCarService = 2;
        static final int TRANSACTION_setCarServiceHelper = 1;

        private static class Proxy implements ICar {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // android.car.ICar
            public int getCarConnectionType() throws android.os.RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.car.ICar");
                    try { this.mRemote.transact(3, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.car.ICar
            public IBinder getCarService(String str) throws android.os.RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.car.ICar");
                    obtain.writeString(str);
                    try { this.mRemote.transact(2, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "android.car.ICar";
            }

            @Override // android.car.ICar
            public void setCarServiceHelper(IBinder iBinder) throws android.os.RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.car.ICar");
                    obtain.writeStrongBinder(iBinder);
                    try { this.mRemote.transact(1, obtain, null, 1); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "android.car.ICar");
        }

        public static ICar asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.car.ICar");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICar)) ? new Proxy(iBinder) : (ICar) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1) {
                parcel.enforceInterface("android.car.ICar");
                setCarServiceHelper(parcel.readStrongBinder());
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("android.car.ICar");
                IBinder carService = getCarService(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(carService);
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    try { return super.onTransact(i, parcel, parcel2, i2); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                }
                parcel2.writeString("android.car.ICar");
                return true;
            }
            parcel.enforceInterface("android.car.ICar");
            int carConnectionType = getCarConnectionType();
            parcel2.writeNoException();
            parcel2.writeInt(carConnectionType);
            return true;
        }
    }

    int getCarConnectionType() throws android.os.RemoteException;

    IBinder getCarService(String str) throws android.os.RemoteException;

    void setCarServiceHelper(IBinder iBinder) throws android.os.RemoteException;
}
