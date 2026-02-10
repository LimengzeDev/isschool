package com.company.NetSDK;

import java.io.Serializable;

public class SDK_CASCADE_AUTHENTICATOR implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szUser = new byte[128];
    public byte[] szPwd = new byte[128];
    public byte[] szSerialNo = new byte[48];
}