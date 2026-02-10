package com.company.NetSDK;

import java.io.Serializable;

public class SDK_MONITORWALL_OUTPUT implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public byte[] szDeviceID = new byte[128];
    public byte[] szName = new byte[128];
}