package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_TRAF_CONGESTION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwChannel;
    public int nCongestionLevel;
    public int nDriveWayID;
    public int nState;
    public NET_TIME stuTime = new NET_TIME();
}