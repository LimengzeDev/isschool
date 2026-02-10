package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_REJECT_USER implements Serializable {
    private static final long serialVersionUID = 1;
    public int nUserCount;
    public SDKDEV_USER_REJECT_INFO[] stuUserInfo = new SDKDEV_USER_REJECT_INFO[10];

    public SDKDEV_REJECT_USER() {
        for (int i = 0; i < 10; i++) {
            this.stuUserInfo[i] = new SDKDEV_USER_REJECT_INFO();
        }
    }
}