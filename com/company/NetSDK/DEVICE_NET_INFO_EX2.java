package com.company.NetSDK;

import java.io.Serializable;

public class DEVICE_NET_INFO_EX2 implements Serializable {
    private static final long serialVersionUID = 1;
    public DEVICE_NET_INFO_EX stuDevInfo = new DEVICE_NET_INFO_EX();
    public byte[] szLocalIP = new byte[64];
}