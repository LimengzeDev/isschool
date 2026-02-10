package com.company.NetSDK;

import java.io.Serializable;

public class NET_DEV_DISKSTATE implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bDiskNum;
    public byte bSignal;
    public byte bSubareaNum;
    public int dwFreeSpace;
    public byte dwStatus;
    public int dwVolume;
}