package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_STORAGE_FAILURE implements Serializable {
    private static final long serialVersionUID = 1;
    public int ActionType;
    public int dwPort;
    public int nChannel;
    public byte[] szProtocol = new byte[128];
    public byte[] szServerAddr = new byte[64];
    public NET_TIME stuTime = new NET_TIME();
}