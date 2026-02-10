package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_DEVICE_ID_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szDeviceID = new byte[64];
    public byte[] szDevName = new byte[64];
}