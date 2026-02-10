package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_DEL_MOBILE_PUSHER_NOTIFICATION implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szRegisterID = new byte[256];
    public byte[] szAppID = new byte[256];
}