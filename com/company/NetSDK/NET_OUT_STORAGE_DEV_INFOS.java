package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_STORAGE_DEV_INFOS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nDevInfosNum;
    public SDK_STORAGE_DEVICE[] stuStoregeDevInfos = new SDK_STORAGE_DEVICE[128];

    public NET_OUT_STORAGE_DEV_INFOS() {
        for (int i = 0; i < 128; i++) {
            this.stuStoregeDevInfos[i] = new SDK_STORAGE_DEVICE();
        }
    }
}