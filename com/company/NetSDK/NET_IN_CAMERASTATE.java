package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_CAMERASTATE implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fCameraStateCallBack cbCamera;
    public int nChannels;
    public int[] pChannels;

    public NET_IN_CAMERASTATE(int i) {
        this.nChannels = i;
        this.pChannels = new int[i];
    }
}