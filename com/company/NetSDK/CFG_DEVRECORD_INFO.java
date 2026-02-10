package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DEVRECORD_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byStatus;
    public byte[] szDevName = new byte[128];
    public byte[] szIP = new byte[256];
    public byte[] szChannel = new byte[128];
    public byte[] szChannelName = new byte[128];
    public byte[] szStoragePosition = new byte[128];
}