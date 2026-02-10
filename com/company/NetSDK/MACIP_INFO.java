package com.company.NetSDK;

import java.io.Serializable;

public class MACIP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szMac = new byte[40];
    public byte[] szIp = new byte[16];
}