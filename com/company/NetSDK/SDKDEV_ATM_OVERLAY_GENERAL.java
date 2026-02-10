package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_ATM_OVERLAY_GENERAL implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwDataSource;
    public byte[][] szProtocol = (byte[][]) Array.newInstance(byte.class, 32, 33);
}