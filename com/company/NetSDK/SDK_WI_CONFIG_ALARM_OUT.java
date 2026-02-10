package com.company.NetSDK;

import java.io.Serializable;

public class SDK_WI_CONFIG_ALARM_OUT implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] address = new byte[64];
    public byte[] name = new byte[64];
}