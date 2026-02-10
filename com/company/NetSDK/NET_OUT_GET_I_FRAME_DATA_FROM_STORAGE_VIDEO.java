package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_I_FRAME_DATA_FROM_STORAGE_VIDEO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nBufferLen;
    public int nRetBufferLen;
    public byte[] szBuffer;

    public NET_OUT_GET_I_FRAME_DATA_FROM_STORAGE_VIDEO(int i) {
        this.nBufferLen = i;
        this.szBuffer = new byte[i];
    }
}