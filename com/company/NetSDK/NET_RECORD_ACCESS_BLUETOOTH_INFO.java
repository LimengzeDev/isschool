package com.company.NetSDK;

import java.io.Serializable;

public class NET_RECORD_ACCESS_BLUETOOTH_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRecNo;
    public byte[] szUserName = new byte[128];
    public byte[] szPassword = new byte[128];
    public byte[] szMac = new byte[32];
    public byte[] szNote = new byte[128];
}