package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDK_STATIC_DETECT_CFG_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byLatch;
    public byte byStaticEn;
    public int nLatch;
    public short wSenseLevel;
    public short wStaticCol;
    public short wStaticRow;
    public byte[][] byDetected = (byte[][]) Array.newInstance(byte.class, 32, 32);
    public SDK_TSECT[][] stSect = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 7, 6);
    public SDK_MSG_HANDLE_EX struHandle = new SDK_MSG_HANDLE_EX();

    public SDK_STATIC_DETECT_CFG_EX() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stSect[i][i2] = new SDK_TSECT();
            }
        }
    }
}