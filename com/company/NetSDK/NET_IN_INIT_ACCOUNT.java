package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_INIT_ACCOUNT implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAccountType;
    public byte[] szUser = new byte[128];
    public byte[] szPwd = new byte[128];
    public byte[] szMac = new byte[40];
}