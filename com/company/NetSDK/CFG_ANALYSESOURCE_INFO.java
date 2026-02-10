package com.company.NetSDK;

import java.io.Serializable;

public class CFG_ANALYSESOURCE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abDeviceInfo;
    public boolean bEnable;
    public int emSourceType;
    public int nChannelID;
    public int nStreamType;
    public AV_CFG_RemoteDevice stuDeviceInfo;
    public byte[] szRemoteDevice = new byte[128];
    public CFG_SOURCE_FILE_INFO stuSourceFile = new CFG_SOURCE_FILE_INFO();

    public CFG_ANALYSESOURCE_INFO(int i) {
        this.stuDeviceInfo = new AV_CFG_RemoteDevice(i);
    }
}