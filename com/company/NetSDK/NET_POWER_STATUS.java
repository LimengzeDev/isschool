package com.company.NetSDK;

import java.io.Serializable;

public class NET_POWER_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nBatteryNum;
    public int nCount;
    public NET_POWER_INFO[] stuPowers = new NET_POWER_INFO[16];
    public NET_BATTERY_INFO[] stuBatteries = new NET_BATTERY_INFO[16];

    public NET_POWER_STATUS() {
        for (int i = 0; i < 16; i++) {
            this.stuPowers[i] = new NET_POWER_INFO();
        }
        for (int i2 = 0; i2 < 16; i2++) {
            this.stuBatteries[i2] = new NET_BATTERY_INFO();
        }
    }
}