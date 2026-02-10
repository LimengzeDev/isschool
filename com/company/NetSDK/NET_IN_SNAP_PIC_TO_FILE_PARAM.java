package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SNAP_PIC_TO_FILE_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public SNAP_PARAMS stuParam = new SNAP_PARAMS();
    public byte[] szFilePath = new byte[260];
}