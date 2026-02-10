package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_AUTHORITY_INFO_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRetAuthInfoCount;
    public NET_AUTH_CLASSIFY_INFO[] stuAuthInfo = new NET_AUTH_CLASSIFY_INFO[256];

    public NET_OUT_GET_AUTHORITY_INFO_LIST() {
        for (int i = 0; i < 256; i++) {
            this.stuAuthInfo[i] = new NET_AUTH_CLASSIFY_INFO();
        }
    }
}