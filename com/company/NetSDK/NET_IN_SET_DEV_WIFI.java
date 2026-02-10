package com.company.NetSDK;

import java.lang.reflect.Array;

public class NET_IN_SET_DEV_WIFI {
    private static final long serialVersionUID = 1;
    public int nConnectedFlag;
    public int nEnable;
    public int nEncryption;
    public int nKeyFlag;
    public int nKeyID;
    public int nKeyType;
    public int nLinkMode;
    public int nPort;
    public byte[] szDevIP = new byte[64];
    public byte[] szSSID = new byte[36];
    public byte[][] szKeys = (byte[][]) Array.newInstance(byte.class, 4, 32);
    public byte[] szWPAKeys = new byte[128];
}