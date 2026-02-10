package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_DOWNLOAD_PIECE_FILE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nNeedLength;
    public int nOffSet;
    public byte[] szFileName = new byte[260];
}