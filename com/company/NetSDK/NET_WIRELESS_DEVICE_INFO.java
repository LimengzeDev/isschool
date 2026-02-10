package com.company.NetSDK;

import java.io.Serializable;

public class NET_WIRELESS_DEVICE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emOnlineState;
    public int emPowerState;
    public byte[] szSerialNumber = new byte[32];
}