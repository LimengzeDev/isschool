package com.company.NetSDK;

import java.io.Serializable;

public class NET_BURN_DEV_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwRemainSpace;
    public int dwTotalSpace;
    public int nDeviceID;
    public byte[] szDevName = new byte[32];
}