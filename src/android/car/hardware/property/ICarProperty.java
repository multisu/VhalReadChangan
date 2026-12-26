package android.car.hardware.property;

import android.car.hardware.CarPropertyConfig;
import android.car.hardware.CarPropertyValue;
import android.car.hardware.property.ICarPropertyEventListener;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public interface ICarProperty extends IInterface {

    public static abstract class Stub extends Binder implements ICarProperty {
        private static final String DESCRIPTOR = "android.car.hardware.property.ICarProperty";
        static final int TRANSACTION_getProperty = 4;
        static final int TRANSACTION_getPropertyList = 3;
        static final int TRANSACTION_registerListener = 1;
        static final int TRANSACTION_setProperty = 5;
        static final int TRANSACTION_unregisterListener = 2;

        private static class Proxy implements ICarProperty {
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

            @Override // android.car.hardware.property.ICarProperty
            public CarPropertyValue getProperty(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    try { this.mRemote.transact(4, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? CarPropertyValue.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.car.hardware.property.ICarProperty
            public List<CarPropertyConfig> getPropertyList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    try { this.mRemote.transact(3, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(CarPropertyConfig.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.car.hardware.property.ICarProperty
            public void registerListener(int i, float f, ICarPropertyEventListener iCarPropertyEventListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeFloat(f);
                    obtain.writeStrongBinder(iCarPropertyEventListener != null ? iCarPropertyEventListener.asBinder() : null);
                    try { this.mRemote.transact(1, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.car.hardware.property.ICarProperty
            public void setProperty(CarPropertyValue carPropertyValue) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (carPropertyValue != null) {
                        obtain.writeInt(1);
                        carPropertyValue.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    try { this.mRemote.transact(5, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.car.hardware.property.ICarProperty
            public void unregisterListener(int i, ICarPropertyEventListener iCarPropertyEventListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iCarPropertyEventListener != null ? iCarPropertyEventListener.asBinder() : null);
                    try { this.mRemote.transact(2, obtain, obtain2, 0); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICarProperty asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ICarProperty)) ? new Proxy(iBinder) : (ICarProperty) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                registerListener(parcel.readInt(), parcel.readFloat(), ICarPropertyEventListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                unregisterListener(parcel.readInt(), ICarPropertyEventListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                List<CarPropertyConfig> propertyList = getPropertyList();
                parcel2.writeNoException();
                parcel2.writeTypedList(propertyList);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                CarPropertyValue property = getProperty(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                if (property != null) {
                    parcel2.writeInt(1);
                    property.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i != 5) {
                if (i != 1598968902) {
                    try { return super.onTransact(i, parcel, parcel2, i2); } catch (android.os.RemoteException e) { throw new RuntimeException(e); }
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            setProperty(parcel.readInt() != 0 ? CarPropertyValue.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    CarPropertyValue getProperty(int i, int i2);

    List<CarPropertyConfig> getPropertyList();

    void registerListener(int i, float f, ICarPropertyEventListener iCarPropertyEventListener);

    void setProperty(CarPropertyValue carPropertyValue);

    void unregisterListener(int i, ICarPropertyEventListener iCarPropertyEventListener);
}
