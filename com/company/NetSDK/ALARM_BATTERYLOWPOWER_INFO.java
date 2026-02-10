package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_BATTERYLOWPOWER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAction;
    public int nBatteryLeft;
    public NET_TIME stTime = new NET_TIME();
}