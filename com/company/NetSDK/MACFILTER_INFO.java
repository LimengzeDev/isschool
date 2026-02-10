package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class MACFILTER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwMacNum;
    public byte[][] szMac = (byte[][]) Array.newInstance(byte.class, 512, 40);
}