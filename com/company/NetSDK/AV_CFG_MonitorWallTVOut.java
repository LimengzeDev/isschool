package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_MonitorWallTVOut implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelID;
    public byte[] szDeviceID = new byte[64];
    public byte[] szName = new byte[64];
}