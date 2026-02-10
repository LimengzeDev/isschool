package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_CONNECTIONSTATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean[] arrZoneStates = new boolean[72];
    public int nZoneRet;
}