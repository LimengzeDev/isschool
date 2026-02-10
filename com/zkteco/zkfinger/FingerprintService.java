package com.zkteco.zkfinger;

public class FingerprintService {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface CBInterface {
        int CheckSensor(int i);
    }

    public static native void ResetCallBack(CBInterface cBInterface);

    public static native void SetCallBack(CBInterface cBInterface);

    public static native int clear();

    public static native int close();

    public static native int count();

    public static native int del(String str);

    public static native int extract(byte[] bArr, int i, int i2, byte[] bArr2, int[] iArr);

    public static native int get(byte[] bArr, String str);

    public static native int identify(byte[] bArr, byte[] bArr2, int i, int i2);

    public static native int init(int[] iArr);

    public static native int merge(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static native int save(byte[] bArr, String str);

    public static native int setParameter(int i, int i2);

    public static native int verify(byte[] bArr, byte[] bArr2);

    public static native int verifyId(byte[] bArr, String str);

    public static native int version(byte[] bArr);

    static {
        System.loadLibrary("zkfinger10");
    }
}