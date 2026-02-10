package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_USE_CHANNEL_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwStreamSize;
    public int nChannelNum;
    public byte[] szUseType = new byte[32];
}