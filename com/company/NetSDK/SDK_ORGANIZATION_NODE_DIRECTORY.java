package com.company.NetSDK;

import java.io.Serializable;

public class SDK_ORGANIZATION_NODE_DIRECTORY implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szName = new byte[64];
    public byte[] szControlID = new byte[128];
}