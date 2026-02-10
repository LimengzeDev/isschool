package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_CAMERA_STATEINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxNum;
    public int nValidNum;
    public NET_CAMERA_STATE_INFO[] pCameraStateInfo;

    public NET_OUT_GET_CAMERA_STATEINFO(int i) {
        this.nMaxNum = i;
        this.pCameraStateInfo = new NET_CAMERA_STATE_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pCameraStateInfo[i2] = new NET_CAMERA_STATE_INFO();
        }
    }
}