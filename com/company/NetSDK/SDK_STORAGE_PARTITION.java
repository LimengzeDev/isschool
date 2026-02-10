package com.company.NetSDK;

import java.io.Serializable;

public class SDK_STORAGE_PARTITION implements Serializable {
    private static final long serialVersionUID = 1;
    public int nFreeSpace;
    public int nStatus;
    public int nTotalSpace;
    public byte[] szName = new byte[128];
    public byte[] szMountOn = new byte[64];
    public byte[] szFileSystem = new byte[16];
}