package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SIMINFO_GET_IMSI implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szIMSI = new byte[32];
    public byte[] szICCID = new byte[32];
}