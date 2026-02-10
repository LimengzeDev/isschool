package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_WLAN_CAPS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bIgnoreNetCardToConn;
    public int[] emWifiCaps = new int[8];
    public int nRetWifiCapsNum;
}