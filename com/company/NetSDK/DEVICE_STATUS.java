package com.company.NetSDK;

import java.io.Serializable;

public class DEVICE_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bDeviceStatus;
    public byte[] szDeviceName = new byte[32];
}