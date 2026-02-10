package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_SMSACTIVATION_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[][] SZSender = (byte[][]) Array.newInstance(byte.class, 100, 32);
    public int dwEnable;
    public int dwSenderNum;
}