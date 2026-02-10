package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_OUT_SCADA_CAPS_ITEM implements Serializable {
    private static final long serialVersionUID = 1;
    public int nValidName;
    public byte[] szDevType = new byte[32];
    public byte[][] szDevName = (byte[][]) Array.newInstance(byte.class, 16, 32);
}