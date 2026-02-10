package com.company.NetSDK;

import java.io.Serializable;

public class NET_MONITORWALL_ENABLE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEanble;
    public byte[] szName = new byte[128];
}