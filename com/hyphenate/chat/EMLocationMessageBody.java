package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMALocationMessageBody;

public class EMLocationMessageBody extends EMMessageBody implements Parcelable {
    public static final Parcelable.Creator<EMLocationMessageBody> CREATOR = new Parcelable.Creator<EMLocationMessageBody>() { // from class: com.hyphenate.chat.EMLocationMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMLocationMessageBody createFromParcel(Parcel parcel) {
            return new EMLocationMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMLocationMessageBody[] newArray(int i) {
            return new EMLocationMessageBody[i];
        }
    };

    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    private EMLocationMessageBody(Parcel parcel) {
        this.emaObject = new EMALocationMessageBody(0.0d, 0.0d, "", "");
        String readString = parcel.readString();
        double readDouble = parcel.readDouble();
        double readDouble2 = parcel.readDouble();
        String readString2 = parcel.readString();
        ((EMALocationMessageBody) this.emaObject).setAddress(readString);
        ((EMALocationMessageBody) this.emaObject).setLatitude(readDouble);
        ((EMALocationMessageBody) this.emaObject).setLongitude(readDouble2);
        ((EMALocationMessageBody) this.emaObject).setBuildingName(readString2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMLocationMessageBody(EMALocationMessageBody eMALocationMessageBody) {
        this.emaObject = eMALocationMessageBody;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    public EMLocationMessageBody(String str, double d, double d2) {
        this.emaObject = new EMALocationMessageBody(d, d2, str, "");
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    public EMLocationMessageBody(String str, double d, double d2, String str2) {
        this.emaObject = new EMALocationMessageBody(d, d2, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return ((EMALocationMessageBody) this.emaObject).address();
    }

    public String getBuildingName() {
        return ((EMALocationMessageBody) this.emaObject).buildingName();
    }

    public double getLatitude() {
        return ((EMALocationMessageBody) this.emaObject).latitude();
    }

    public double getLongitude() {
        return ((EMALocationMessageBody) this.emaObject).longitude();
    }

    public String toString() {
        return "location:" + ((EMALocationMessageBody) this.emaObject).address() + ",lat:" + ((EMALocationMessageBody) this.emaObject).latitude() + ",lng:" + ((EMALocationMessageBody) this.emaObject).longitude() + ",build:" + ((EMALocationMessageBody) this.emaObject).buildingName();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(((EMALocationMessageBody) this.emaObject).address());
        parcel.writeDouble(((EMALocationMessageBody) this.emaObject).latitude());
        parcel.writeDouble(((EMALocationMessageBody) this.emaObject).longitude());
        parcel.writeString(((EMALocationMessageBody) this.emaObject).buildingName());
    }
}