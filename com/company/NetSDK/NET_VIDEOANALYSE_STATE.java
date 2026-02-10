package com.company.NetSDK;

import java.io.Serializable;

public class NET_VIDEOANALYSE_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwProgress;
    public byte[] szState = new byte[64];
    public byte[] szFailedCode = new byte[64];
}