package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_WATERMAKE_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nEnable;
    public int nKey;
    public int nStream;
    public byte[] szLetterData = new byte[128];
    public byte[] szData = new byte[4096];
}