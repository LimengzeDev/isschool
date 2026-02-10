package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_WLAN_ACCESSPOINT implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szSSID = new byte[36];
    public byte[] szName = new byte[32];
}