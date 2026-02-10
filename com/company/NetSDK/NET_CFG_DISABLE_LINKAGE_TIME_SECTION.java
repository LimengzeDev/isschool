package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_CFG_DISABLE_LINKAGE_TIME_SECTION implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public SDK_TSECT[][] stuTimeSection = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 8, 6);

    public NET_CFG_DISABLE_LINKAGE_TIME_SECTION() {
        for (int i = 0; i < 8; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuTimeSection[i][i2] = new SDK_TSECT();
            }
        }
    }
}