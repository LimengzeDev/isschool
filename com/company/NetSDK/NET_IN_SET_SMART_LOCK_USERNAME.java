package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_SMART_LOCK_USERNAME implements Serializable {
    private static final long serialVersionUID = 1;
    public int emType;
    public byte[] szSerialNumber = new byte[32];
    public byte[] szUserID = new byte[16];
    public byte[] szName = new byte[32];
}