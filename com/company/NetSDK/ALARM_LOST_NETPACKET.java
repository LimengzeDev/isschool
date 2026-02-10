package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_LOST_NETPACKET implements Serializable {
    private static final long serialVersionUID = 1;
    public int ActionType;
    public int dwRemotePort;
    public int nChannelID;
    public int nStreamType;
    public byte[] szRemoteIP = new byte[16];
    public NET_TIME stuTime = new NET_TIME();
}