package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_UNIFIEDINFOCOLLECT_GET_DEVSTATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public int emTamperState;
    public NET_DEVSTATUS_POWER_INFO stuPowerInfo = new NET_DEVSTATUS_POWER_INFO();
    public NET_DEVSTATUS_NET_INFO stuNetInfo = new NET_DEVSTATUS_NET_INFO();
    public byte[] szVersion = new byte[32];
}