package com.company.NetSDK;

import java.io.Serializable;

public class NET_CB_BURNSTATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwRemainSpace;
    public int dwTotalSpace;
    public int nRemainTime;
    public String szDeviceName;
    public String szFileName;
    public String szState;
}