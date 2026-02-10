package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_REGISTER_GROUP implements Serializable {
    private static final long serialVersionUID = 1;
    public int nGroupCount;
    public int nIndex;
    public byte[][] szGroup = (byte[][]) Array.newInstance(byte.class, 64, 64);
}