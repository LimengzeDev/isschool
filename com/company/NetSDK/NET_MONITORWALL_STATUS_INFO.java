package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_MONITORWALL_STATUS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCollectionNum;
    public int nInterval;
    public byte[][] szCollections = (byte[][]) Array.newInstance(byte.class, 64, 64);
    public byte[] szName = new byte[64];
}