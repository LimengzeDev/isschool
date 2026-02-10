package com.company.NetSDK;

import java.io.Serializable;

public class DEVICE_NET_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byIPVersion;
    public byte byInitStatus;
    public byte byManuFactory;
    public byte byPwdResetWay;
    public int nPort;
    public byte[] szIP = new byte[16];
    public byte[] szSubmask = new byte[16];
    public byte[] szGateway = new byte[16];
    public byte[] szMac = new byte[40];
    public byte[] szDeviceType = new byte[32];
}