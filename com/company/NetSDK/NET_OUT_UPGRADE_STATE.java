package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_UPGRADE_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emState;
    public int emType;
    public int nProgress;
    public byte[] szOldVersion = new byte[64];
    public byte[] szNewVersion = new byte[64];
}