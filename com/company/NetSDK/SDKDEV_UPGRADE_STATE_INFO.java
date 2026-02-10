package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_UPGRADE_STATE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public long dwProgress;
    public int nState;
    public byte[] szOldVersion = new byte[64];
    public byte[] szNewVersion = new byte[64];
}