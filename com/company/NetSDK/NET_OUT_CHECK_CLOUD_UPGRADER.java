package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_CHECK_CLOUD_UPGRADER implements Serializable {
    private static final long serialVersionUID = 1;
    public int emPackageType;
    public int emState;
    public byte[] szOldVersion = new byte[64];
    public byte[] szNewVersion = new byte[64];
    public byte[] szAttention = new byte[2048];
    public byte[] szPackageURL = new byte[256];
    public byte[] szPackageID = new byte[64];
    public byte[] szCheckSum = new byte[64];
    public byte[] szBuildTime = new byte[32];
}