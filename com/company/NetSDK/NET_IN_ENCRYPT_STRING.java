package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_ENCRYPT_STRING implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szCard = new byte[33];
    public byte[] szKey = new byte[33];
}