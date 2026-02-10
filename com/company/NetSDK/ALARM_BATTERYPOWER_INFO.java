package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_BATTERYPOWER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nPercent;
    public NET_TIME stuTime = new NET_TIME();
}