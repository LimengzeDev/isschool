package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_INIT_DEVICE_ACCESS implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byNetAccess;
    public byte byUpgradeCheck;
    public byte[] szMac = new byte[40];
    public byte[] szUserName = new byte[128];
    public byte[] szPwd = new byte[128];
}