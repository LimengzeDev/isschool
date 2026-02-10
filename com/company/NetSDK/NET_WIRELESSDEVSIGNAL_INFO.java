package com.company.NetSDK;

import java.io.Serializable;

public class NET_WIRELESSDEVSIGNAL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szDevSN = new byte[32];
    public int unSignal;
}