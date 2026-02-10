package com.company.NetSDK;

import java.io.Serializable;

public class NET_PTZ_PRESET implements Serializable {
    private static final long serialVersionUID = 1;
    public int nIndex;
    public byte[] szName = new byte[64];
}