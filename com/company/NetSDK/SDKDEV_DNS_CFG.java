package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_DNS_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szPrimaryIp = new byte[16];
    public byte[] szSecondaryIp = new byte[16];
}