package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ALARMCLEAR_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int bEventAction;
    public int nChannelID;
    public NET_TIME stuTime = new NET_TIME();
}