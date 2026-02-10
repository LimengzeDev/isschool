package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_IPV6_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAutoGet;
    public int dwPreFix;
    public byte[] szLinkAddr = new byte[44];
    public byte[] szHostIP = new byte[40];
    public byte[] szGateWay = new byte[40];
    public byte[] szPrimaryDns = new byte[40];
    public byte[] szSecondDns = new byte[40];
}