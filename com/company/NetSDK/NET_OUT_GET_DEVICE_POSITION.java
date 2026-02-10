package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_DEVICE_POSITION implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szPosition = new byte[512];
}