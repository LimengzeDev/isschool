package com.company.NetSDK;

import java.io.Serializable;

public class NET_REMOTE_COLLECT_FILE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nFileSize;
    public byte[] szFilePath = new byte[260];
}