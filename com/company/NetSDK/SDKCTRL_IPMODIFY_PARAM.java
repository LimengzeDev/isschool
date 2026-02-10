package com.company.NetSDK;

import java.io.Serializable;

public class SDKCTRL_IPMODIFY_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szRemoteIP = new byte[64];
    public byte[] szSubmask = new byte[16];
    public byte[] szGateway = new byte[64];
    public byte[] szMac = new byte[40];
    public byte[] szDeviceType = new byte[32];
}