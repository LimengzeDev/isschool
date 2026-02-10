package com.company.NetSDK;

import java.io.Serializable;

public class NET_SPLIT_WINDOW_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nWindowID;
    public int nZOrder;
    public byte[] szControlID = new byte[128];
}