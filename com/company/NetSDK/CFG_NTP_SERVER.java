package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NTP_SERVER implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nPort;
    public byte[] szAddress = new byte[256];
}