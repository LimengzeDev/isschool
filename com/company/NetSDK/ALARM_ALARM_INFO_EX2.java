package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ALARM_INFO_EX2 implements Serializable {
    private static final long serialVersionUID = 1;
    public int emDefenceAreaType;
    public int emSenseType;
    public int nAction;
    public int nChannelID;
    public int nCount;
    public int nEventID;
    public NET_TIME stuTime = new NET_TIME();
    public SDK_MSG_HANDLE_EX stuEventHandler = new SDK_MSG_HANDLE_EX();
    public byte[] szName = new byte[32];
    public NET_GPS_STATUS_INFO stuGPS = new NET_GPS_STATUS_INFO();
    public byte[] szUserID = new byte[32];
    public byte[] szUserName = new byte[128];
    public byte[] szSN = new byte[32];
}