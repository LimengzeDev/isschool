package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_NETACCESS implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byInitStaus;
    public byte[] szMac = new byte[40];
    public byte[] szSecurity = new byte[16];
}