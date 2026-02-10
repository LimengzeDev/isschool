package com.company.NetSDK;

import java.io.Serializable;

public class NET_VKINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAlgorithmType;
    public int nRetVKIDLen;
    public int nRetVKLen;
    public byte[] szVKID = new byte[128];
    public byte[] szVK = new byte[128];
}