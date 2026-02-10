package com.company.NetSDK;

import java.io.Serializable;

public class NET_CFG_WIFI_INSTALL_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public int emMountMode;
    public byte[] szCountry = new byte[4];
}