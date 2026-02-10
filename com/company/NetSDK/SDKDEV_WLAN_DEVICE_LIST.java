package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_WLAN_DEVICE_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bWlanDevCount;
    public SDKDEV_WLAN_DEVICE[] lstWlanDev = new SDKDEV_WLAN_DEVICE[10];

    public SDKDEV_WLAN_DEVICE_LIST() {
        for (int i = 0; i < 10; i++) {
            this.lstWlanDev[i] = new SDKDEV_WLAN_DEVICE();
        }
    }
}