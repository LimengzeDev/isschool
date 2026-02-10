package com.company.NetSDK;

import java.io.Serializable;

public class SDK_LOG_ITEM implements Serializable {
    private static final long serialVersionUID = 1;
    public byte data;
    public short type;
    public SDKDEVTIME time = new SDKDEVTIME();
    public byte[] context = new byte[8];
}