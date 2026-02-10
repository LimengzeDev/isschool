package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class DEVICE_IP_SEARCH_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nIpNum;
    public byte[][] szIP = (byte[][]) Array.newInstance(byte.class, 256, 64);
}