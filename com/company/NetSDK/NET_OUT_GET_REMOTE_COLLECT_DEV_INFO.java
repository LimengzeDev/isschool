package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_REMOTE_COLLECT_DEV_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nInfoNum;
    public NET_REMOTE_COLLECT_DEV_INFO[] stuInfos = new NET_REMOTE_COLLECT_DEV_INFO[8];

    public NET_OUT_GET_REMOTE_COLLECT_DEV_INFO() {
        for (int i = 0; i < 8; i++) {
            this.stuInfos[i] = new NET_REMOTE_COLLECT_DEV_INFO();
        }
    }
}