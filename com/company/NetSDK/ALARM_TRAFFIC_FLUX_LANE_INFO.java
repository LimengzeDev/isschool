package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_TRAFFIC_FLUX_LANE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nFlow;
    public int nLane;
    public int nState;
    public NET_TIME stuCurTime = new NET_TIME();
}