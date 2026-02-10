package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_IN_WLAN_CONFIG_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emEncryption;
    public int nChannel;
    public int nKeyID;
    public byte[] szBSSID = new byte[18];
    public byte[] szSSID = new byte[32];
    public byte[][] szKeys = (byte[][]) Array.newInstance(byte.class, 4, 128);
}