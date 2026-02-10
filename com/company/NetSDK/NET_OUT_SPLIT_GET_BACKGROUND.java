package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SPLIT_GET_BACKGROUND implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public byte[] szFileName = new byte[256];
}