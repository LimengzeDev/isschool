package com.company.NetSDK;

import java.io.Serializable;

public class NET_MOBILE_PUSH_NOTIFY_CFG_DEL implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szRegisterID = new byte[256];
    public byte[] szAppID = new byte[256];
}