package android.car.hardware.property;

import android.car.hardware.CarPropertyValue;
import android.os.Parcel;
import android.os.Parcelable;

/**
 * Реальная реализация из прошивки (та же, что в ClimateApp).
 * Формат parcel: int eventType + Parcelable CarPropertyValue — именно так
 * CarService десериализует события (createTypedArrayList(CREATOR)).
 * Раньше был пустой заглушкой (слушатели событий не использовались);
 * секция 11 VehicleEventsSection использует события VHAL.
 */
public class CarPropertyEvent implements Parcelable {
    public static final Parcelable.Creator<CarPropertyEvent> CREATOR = new Parcelable.Creator<CarPropertyEvent>() {
        @Override
        public CarPropertyEvent createFromParcel(Parcel parcel) {
            return new CarPropertyEvent(parcel);
        }

        @Override
        public CarPropertyEvent[] newArray(int size) {
            return new CarPropertyEvent[size];
        }
    };

    public static final int PROPERTY_EVENT_ERROR = 1;
    public static final int PROPERTY_EVENT_PROPERTY_CHANGE = 0;

    public final CarPropertyValue<?> mCarPropertyValue;
    public final int mEventType;

    public CarPropertyEvent(int eventType, CarPropertyValue<?> value) {
        this.mEventType = eventType;
        this.mCarPropertyValue = value;
    }

    public CarPropertyEvent(Parcel parcel) {
        this.mEventType = parcel.readInt();
        this.mCarPropertyValue = (CarPropertyValue<?>) parcel.readParcelable(CarPropertyValue.class.getClassLoader());
    }

    public CarPropertyValue<?> getCarPropertyValue() {
        return this.mCarPropertyValue;
    }

    public int getEventType() {
        return this.mEventType;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeInt(this.mEventType);
        parcel.writeParcelable(this.mCarPropertyValue, flags);
    }

    @Override
    public String toString() {
        return "CarPropertyEvent{mEventType=" + this.mEventType
                + ", mCarPropertyValue=" + this.mCarPropertyValue + "}";
    }
}
