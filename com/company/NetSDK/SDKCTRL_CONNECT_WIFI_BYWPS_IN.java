package com.company.NetSDK;

import java.io.Serializable;

public class SDKCTRL_CONNECT_WIFI_BYWPS_IN implements Serializable {
    private static final long serialVersionUID = 1;
    public int nType;
    public byte[] szSSID = new byte[36];
    public byte[] szApPin = new byte[16];
    public byte[] szWLanPin = new byte[16];
}