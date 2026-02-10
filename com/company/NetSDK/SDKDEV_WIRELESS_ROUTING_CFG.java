package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_WIRELESS_ROUTING_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAutoChannelSelect;
    public boolean bEnable;
    public boolean bHideSSID;
    public int nChannel;
    public int nEncryption;
    public int nSafeType;
    public byte[] szSSID = new byte[36];
    public byte[] szIP = new byte[16];
    public byte[] szSubMark = new byte[16];
    public byte[] szGateWay = new byte[16];
    public byte[] szCountry = new byte[32];
    public byte[] szKey = new byte[32];
}