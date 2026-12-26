package android.car.hardware.property;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public interface ICarPropertyEventListener extends IInterface {

    public static abstract class Stub extends Binder implements ICarPropertyEventListener {
        private static final String DESCRIPTOR = "android.car.hardware.property.ICarPropertyEventListener";
        static final int TRANSACTION_onEvent = 1;

        private static class Proxy implements ICarPropertyEventListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.car.hardware.property.ICarPropertyEventListener
            public void onEvent(List<CarPropertyEvent> list) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeTypedList(list);
                    try { this.mRemote.transact(1, obtain, null, 1); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICarPropertyEventListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICarPropertyEventListener)) ? new Proxy(iBinder) : (ICarPropertyEventListener) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onEvent(parcel.createTypedArrayList(CarPropertyEvent.CREATOR));
                return true;
            }
            if (i != 1598968902) {
                try { return super.onTransact(i, parcel, parcel2, i2); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
    }

    void onEvent(List<CarPropertyEvent> list);
}
