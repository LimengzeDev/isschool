package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFIC_FLOWSTAT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public int nEventID;
    public int nLaneCnt;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_TRAFFICFLOWSTAT[] stTrafficFlowStats = new SDK_TRAFFICFLOWSTAT[8];

    public DEV_EVENT_TRAFFIC_FLOWSTAT_INFO() {
        for (int i = 0; i < 8; i++) {
            this.stTrafficFlowStats[i] = new SDK_TRAFFICFLOWSTAT();
        }
    }
}