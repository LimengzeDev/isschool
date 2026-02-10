package com.company.NetSDK;

import java.io.Serializable;

public class CFG_SERVER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPort;
    public byte[] szAddress = new byte[256];
}