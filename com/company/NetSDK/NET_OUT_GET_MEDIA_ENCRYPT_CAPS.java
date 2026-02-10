package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_MEDIA_ENCRYPT_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxCapsInfoCount;
    public int nRetCapsInfoCount;
    public NET_MEDIA_ENCRYPT_CAPS_INFO[] pstuCapsInfo;

    public NET_OUT_GET_MEDIA_ENCRYPT_CAPS(int i) {
        this.nMaxCapsInfoCount = i;
        this.pstuCapsInfo = new NET_MEDIA_ENCRYPT_CAPS_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuCapsInfo[i2] = new NET_MEDIA_ENCRYPT_CAPS_INFO();
        }
    }
}