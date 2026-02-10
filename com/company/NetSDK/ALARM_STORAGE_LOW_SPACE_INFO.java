package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_STORAGE_LOW_SPACE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAction;
    public long nFreeSpace;
    public int nPercent;
    public long nTotalSpace;
    public byte[] szName = new byte[128];
    public byte[] szDevice = new byte[128];
    public byte[] szGroup = new byte[128];
}