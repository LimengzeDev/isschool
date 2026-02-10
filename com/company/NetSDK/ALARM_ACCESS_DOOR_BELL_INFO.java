package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ACCESS_DOOR_BELL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelID;
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] szName = new byte[16];
    public byte[] szWirelessDevSN = new byte[32];
}