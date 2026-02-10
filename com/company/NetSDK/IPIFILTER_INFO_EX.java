package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class IPIFILTER_INFO_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[][] SZIP = (byte[][]) Array.newInstance(byte.class, 512, 16);
    public int dwIPNum;
}