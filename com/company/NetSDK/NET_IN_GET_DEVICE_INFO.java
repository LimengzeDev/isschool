package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_GET_DEVICE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAttributePort;
    public byte[] szDevice = new byte[128];
    public byte[] szAttributeIP = new byte[32];
    public byte[] szAttributeUsername = new byte[128];
    public byte[] szAttributePassword = new byte[128];
    public byte[] szAttributeManufacturer = new byte[128];
}