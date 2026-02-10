package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_DIALINACTIVATION_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[][] SZCaller = (byte[][]) Array.newInstance(byte.class, 100, 32);
    public int dwCallerNum;
    public int dwEnable;
}