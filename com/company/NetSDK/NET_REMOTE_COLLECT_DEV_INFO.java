package com.company.NetSDK;

import java.io.Serializable;

public class NET_REMOTE_COLLECT_DEV_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emStatus;
    public int emType;
    public int nFileInfoNum;
    public NET_REMOTE_COLLECT_FILE_INFO[] stuFileInfos = new NET_REMOTE_COLLECT_FILE_INFO[128];

    public NET_REMOTE_COLLECT_DEV_INFO() {
        for (int i = 0; i < 128; i++) {
            this.stuFileInfos[i] = new NET_REMOTE_COLLECT_FILE_INFO();
        }
    }
}