package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_DOWNLOAD_PIECE_FILE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nBufferLen;
    public int nFileLength;
    public int nPacketLength;
    public byte[] szBuffer;

    public NET_OUT_DOWNLOAD_PIECE_FILE(int i) {
        this.nBufferLen = i;
        this.szBuffer = new byte[i];
    }
}