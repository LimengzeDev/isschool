package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_DESCRIPTION_FOR_RESET_PWD implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byInitStatus;
    public byte[] szUserName = new byte[128];
    public byte[] szMac = new byte[40];
}