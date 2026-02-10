package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_LIGHTINGLINK_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int emLightLinkType;
    public int nFilckerIntevalTime;
    public int nLightDuration;
    public SDK_TSECT[][] stuWhiteLightTimeSection = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 8, 6);

    public NET_LIGHTINGLINK_INFO() {
        for (int i = 0; i < 8; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuWhiteLightTimeSection[i][i2] = new SDK_TSECT();
            }
        }
    }
}