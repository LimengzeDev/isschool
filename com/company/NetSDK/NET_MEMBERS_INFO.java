package com.company.NetSDK;

import java.io.Serializable;

public class NET_MEMBERS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szName = new byte[32];
    public byte[] szMobile = new byte[16];
    public byte[] szEmail = new byte[32];
    public byte[] szOrganization = new byte[64];
}