package com.company.NetSDK;

import java.io.Serializable;

public class NET_WPS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emConnType;
    public byte[] szPIN = new byte[32];
}