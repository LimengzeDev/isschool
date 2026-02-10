package com.company.NetSDK;

import java.io.Serializable;

public class NET_LOGIN_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSpecCap;
    public int emTlsPolicy;
    public int wDVRPort;
    public byte[] szDVRIP = new byte[256];
    public byte[] szUserName = new byte[64];
    public byte[] szPassword = new byte[64];
}