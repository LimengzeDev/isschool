package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_GET_SMART_LOCK_REGISTER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nOffset;
    public byte[] szSerialNumber = new byte[32];
}