package com.company.NetSDK;

import java.io.Serializable;

public class NET_DHCP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nLeaseTime;
    public byte[] szStartIP = new byte[46];
    public byte[] szStopIP = new byte[46];
}