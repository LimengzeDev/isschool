package com.company.NetSDK;

import java.io.Serializable;

public class NET_PUSH_SERVER_INFO_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPort;
    public byte[] szAddress = new byte[1024];
}