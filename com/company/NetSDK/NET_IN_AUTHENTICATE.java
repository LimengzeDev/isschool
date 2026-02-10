package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_AUTHENTICATE implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szPassword = new byte[128];
}