package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_BACKUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byBus;
    public byte byType;
    public int nCapability;
    public int nRemain;
    public byte[] szName = new byte[32];
    public byte[] szDirectory = new byte[128];
}