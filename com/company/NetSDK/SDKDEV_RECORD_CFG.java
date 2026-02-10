package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_RECORD_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byPreRecordLen;
    public byte byRecordType;
    public byte byRedundancyEn;
    public SDK_TSECT[][] stSect = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 7, 6);

    public SDKDEV_RECORD_CFG() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stSect[i][i2] = new SDK_TSECT();
            }
        }
    }
}