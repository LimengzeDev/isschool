package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_PROFILE_ALARM_TRANSMIT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public int emAlarmType;
    public int emDevSrcType;
    public int emSenseMethod;
    public int nAction;
    public int nChannelID;
    public int nEventID;
    public byte[] szName = new byte[128];
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] szUserID = new byte[32];
}