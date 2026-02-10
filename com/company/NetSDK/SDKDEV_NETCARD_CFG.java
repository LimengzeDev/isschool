package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_NETCARD_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[][] cardInfo = (byte[][]) Array.newInstance(byte.class, 128, 32);
    public int nCardNum;
}