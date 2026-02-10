package com.company.NetSDK;

import java.io.Serializable;

public class NET_DEV_BURNING implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwBusType;
    public byte[] dwDriverName = new byte[32];
    public int dwDriverType;
    public int dwRemainSpace;
    public int dwTotalSpace;
}