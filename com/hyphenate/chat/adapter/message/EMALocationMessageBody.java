package com.hyphenate.chat.adapter.message;

public class EMALocationMessageBody extends EMAMessageBody {
    public String address;
    public String buildingName;
    public double latitude;
    public double longitude;

    private EMALocationMessageBody() {
        nativeInit(0.0d, 0.0d, "", "");
    }

    public EMALocationMessageBody(double d, double d2, String str, String str2) {
        nativeInit(d, d2, str, str2);
    }

    public EMALocationMessageBody(EMALocationMessageBody eMALocationMessageBody) {
        nativeInit(eMALocationMessageBody);
    }

    public String address() {
        return nativeaddress();
    }

    public String buildingName() {
        return nativebuildingName();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public double latitude() {
        return nativelatitude();
    }

    public double longitude() {
        return nativelongitude();
    }

    native void nativeFinalize();

    native void nativeInit(double d, double d2, String str, String str2);

    native void nativeInit(EMALocationMessageBody eMALocationMessageBody);

    native String nativeaddress();

    native String nativebuildingName();

    native double nativelatitude();

    native double nativelongitude();

    native void nativesetAddress(String str);

    native void nativesetBuildingName(String str);

    native void nativesetLatitude(double d);

    native void nativesetLongitude(double d);

    public void setAddress(String str) {
        nativesetAddress(str);
    }

    public void setBuildingName(String str) {
        nativesetBuildingName(str);
    }

    public void setLatitude(double d) {
        nativesetLatitude(d);
    }

    public void setLongitude(double d) {
        nativesetLongitude(d);
    }
}