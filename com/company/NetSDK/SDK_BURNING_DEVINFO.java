package com.company.NetSDK;

import java.io.Serializable;

public class SDK_BURNING_DEVINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwDevNum;
    public NET_DEV_BURNING[] stDevs = new NET_DEV_BURNING[32];

    public SDK_BURNING_DEVINFO() {
        for (int i = 0; i < 32; i++) {
            this.stDevs[i] = new NET_DEV_BURNING();
        }
    }
}