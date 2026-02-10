package com.company.NetSDK;

import java.io.Serializable;

public class NET_FILTER_ADDRESS_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEffective;
    public byte[] szMAC = new byte[40];
    public byte[] szDescribeText = new byte[256];
}