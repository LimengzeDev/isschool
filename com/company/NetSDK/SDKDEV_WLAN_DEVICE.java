package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_WLAN_DEVICE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nEncryption;
    public int nLinkMode;
    public byte[] szSSID = new byte[36];
}