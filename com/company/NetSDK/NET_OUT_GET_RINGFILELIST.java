package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_OUT_GET_RINGFILELIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRingFileNum;
    public byte[][] szRingFileList = (byte[][]) Array.newInstance(byte.class, 64, 64);
}