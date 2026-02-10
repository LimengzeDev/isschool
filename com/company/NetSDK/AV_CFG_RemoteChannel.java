package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_RemoteChannel implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nChannel;
    public byte[] szDeviceID = new byte[64];
}