package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_BUS_PAD_SHUTDOWN_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bConfirm;
    public int dwUtc;
    public int nDelayTime;
    public NET_TIME_EX stuUtcTime = new NET_TIME_EX();
}