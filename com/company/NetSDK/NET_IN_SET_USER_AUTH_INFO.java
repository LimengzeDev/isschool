package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_USER_AUTH_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szPassword = new byte[128];
    public byte[] szPasswordHint = new byte[128];
    public byte[] szPhoneNo = new byte[32];
    public byte[] szEmail = new byte[128];
}