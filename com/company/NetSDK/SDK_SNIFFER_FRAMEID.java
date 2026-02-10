package com.company.NetSDK;

import java.io.Serializable;

public class SDK_SNIFFER_FRAMEID implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] Key = new byte[16];
    public int Length;
    public int Offset;
}