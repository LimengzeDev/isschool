package com.company.NetSDK;

import java.io.Serializable;

public class NET_PROXY_SERVER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPort;
    public byte[] szIP = new byte[40];
}