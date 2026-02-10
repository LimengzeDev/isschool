package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDK_INFRARED_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nAlarmInPattern;
    public int nAlarmOutPattern;
    public int nAlarmSmoothTime;
    public int nDefendAreaType;
    public int nDefendEfectTime;
    public int nSensorType;
    public byte[] szAlarmName = new byte[64];
    public byte[] szAlarmInAddress = new byte[64];
    public SDK_TSECT[][] stSect = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 7, 6);
    public SDK_MSG_HANDLE struHandle = new SDK_MSG_HANDLE();

    public SDK_INFRARED_INFO() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stSect[i][i2] = new SDK_TSECT();
            }
        }
    }
}