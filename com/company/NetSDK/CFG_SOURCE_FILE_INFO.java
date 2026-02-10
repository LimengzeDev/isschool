package com.company.NetSDK;

import java.io.Serializable;

public class CFG_SOURCE_FILE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emFileType;
    public byte[] szFilePath = new byte[260];
}