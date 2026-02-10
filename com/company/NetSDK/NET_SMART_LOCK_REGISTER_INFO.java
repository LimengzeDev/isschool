package com.company.NetSDK;

import java.io.Serializable;

public class NET_SMART_LOCK_REGISTER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emType;
    public byte[] szUserID = new byte[16];
    public byte[] szName = new byte[32];
}