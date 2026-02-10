package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_CONTACT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szPhoneNumber = new byte[32];
    public byte[] szMail = new byte[64];
}