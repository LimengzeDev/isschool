package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_BURN_GET_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emErrorCode;
    public int emExtMode;
    public int emMode;
    public int emPack;
    public int emState;
    public int nChannelCount;
    public int nDevMask;
    public int nFileIndex;
    public int nRemainTime;
    public int[] nChannels = new int[32];
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_BURN_DEV_STATE[] stuDevState = new NET_BURN_DEV_STATE[32];

    public NET_OUT_BURN_GET_STATE() {
        for (int i = 0; i < 32; i++) {
            this.stuDevState[i] = new NET_BURN_DEV_STATE();
        }
    }
}