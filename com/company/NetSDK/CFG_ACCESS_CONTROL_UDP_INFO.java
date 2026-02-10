package com.company.NetSDK;

import java.io.Serializable;

public class CFG_ACCESS_CONTROL_UDP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPort;
    public byte[] szAddress = new byte[64];
}