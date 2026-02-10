package com.company.NetSDK;

import java.io.Serializable;

public class SDK_POWER_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nBatteryNum;
    public int nCount;
    public SDK_POWER_INFO[] stuPowers = new SDK_POWER_INFO[16];
    public SDK_BATTERY_INFO[] stuBatteries = new SDK_BATTERY_INFO[16];

    public SDK_POWER_STATUS() {
        for (int i = 0; i < 16; i++) {
            this.stuPowers[i] = new SDK_POWER_INFO();
        }
        for (int i2 = 0; i2 < 16; i2++) {
            this.stuBatteries[i2] = new SDK_BATTERY_INFO();
        }
    }
}