package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_MMS_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[][] SZReceiver = (byte[][]) Array.newInstance(byte.class, 100, 32);
    public byte[] SZTitle = new byte[32];
    public byte byType;
    public int dwEnable;
    public int dwReceiverNum;
}