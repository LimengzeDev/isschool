package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_SHIELD_USER implements Serializable {
    private static final long serialVersionUID = 1;
    public int nUserCount;
    public SDKDEV_USER_SHIELD_INFO[] stuUserInfo = new SDKDEV_USER_SHIELD_INFO[10];

    public SDKDEV_SHIELD_USER() {
        for (int i = 0; i < 10; i++) {
            this.stuUserInfo[i] = new SDKDEV_USER_SHIELD_INFO();
        }
    }
}