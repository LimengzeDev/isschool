package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_STARTSERACH_DEVICE implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fSearchDevicesCBEx cbSearchDevices;
    public int emSendType;
    public byte[] szLocalIp = new byte[64];
}