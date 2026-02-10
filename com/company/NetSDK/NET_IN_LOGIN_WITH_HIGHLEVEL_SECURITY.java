package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_LOGIN_WITH_HIGHLEVEL_SECURITY implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSpecCap;
    public int nPort;
    public byte[] szIP = new byte[64];
    public byte[] szUserName = new byte[64];
    public byte[] szPassword = new byte[64];
}