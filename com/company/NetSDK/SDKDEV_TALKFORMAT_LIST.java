package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_TALKFORMAT_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nSupportNum;
    public SDKDEV_TALKDECODE_INFO[] type = new SDKDEV_TALKDECODE_INFO[64];

    public SDKDEV_TALKFORMAT_LIST() {
        for (int i = 0; i < 64; i++) {
            this.type[i] = new SDKDEV_TALKDECODE_INFO();
        }
    }
}