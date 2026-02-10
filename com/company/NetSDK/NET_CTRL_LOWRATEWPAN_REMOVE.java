package com.company.NetSDK;

import java.io.Serializable;

public class NET_CTRL_LOWRATEWPAN_REMOVE implements Serializable {
    private static final long serialVersionUID = 1;
    public long nWirelessId;
    public byte[] szSerialNumber = new byte[32];
}