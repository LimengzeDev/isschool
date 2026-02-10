package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_LOST_RECORD implements Serializable {
    private static final long serialVersionUID = 1;
    public int ActionType;
    public int nChannelID;
    public int nStreamType;
    public NET_TIME stuTime = new NET_TIME();
}