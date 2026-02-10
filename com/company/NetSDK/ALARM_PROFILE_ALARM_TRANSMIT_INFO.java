package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_PROFILE_ALARM_TRANSMIT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAlarmType;
    public int emDevSrcType;
    public int emSenseMethod;
    public int nAction;
    public int nChannelID;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szUserID = new byte[128];
}