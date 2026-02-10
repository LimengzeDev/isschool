package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SNAP_PIC_TO_FILE_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwPicBufLen;
    public int dwPicBufRetLen;
    public byte[] szPicBuf;

    public NET_OUT_SNAP_PIC_TO_FILE_PARAM(int i) {
        this.dwPicBufLen = i;
        this.szPicBuf = new byte[i];
    }
}