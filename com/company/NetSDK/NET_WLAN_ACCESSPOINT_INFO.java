package com.company.NetSDK;

import java.io.Serializable;

public class NET_WLAN_ACCESSPOINT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAuthMode;
    public int nEncrAlgr;
    public int nStrength;
    public byte[] szSSID = new byte[36];
}