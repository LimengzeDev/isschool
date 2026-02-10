package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_SUPPORTED_COMP implements Serializable {
    private static final long serialVersionUID = 1;
    public int nSupportedData;
    public byte[][] szSupportedData = (byte[][]) Array.newInstance(byte.class, 8, 16);
}