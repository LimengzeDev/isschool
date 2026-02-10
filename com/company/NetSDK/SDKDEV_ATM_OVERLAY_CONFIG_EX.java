package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_ATM_OVERLAY_CONFIG_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bLocation;
    public byte bMode;
    public byte bRecordSrcKeyNum;
    public int dwDataSource;
    public int nLatchTime;
    public byte[] szProtocol = new byte[33];
    public int[] dwChannelMask = new int[8];
    public int[] nRecordSrcKey = new int[256];
}