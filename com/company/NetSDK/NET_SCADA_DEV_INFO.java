package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_DEV_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emDevStatus;
    public byte[] szDeviceID = new byte[32];
    public byte[] szDeviceName = new byte[32];
}