package com.company.NetSDK;

import java.io.Serializable;

public class SDK_PIC_INFO_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwFileLenth;
    public byte[] szFilePath = new byte[260];
}