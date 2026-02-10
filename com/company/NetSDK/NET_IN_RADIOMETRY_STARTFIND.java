package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_RADIOMETRY_STARTFIND implements Serializable {
    private static final long serialVersionUID = 1;
    public int emPeriod;
    public int nChannel;
    public int nMeterType;
    public NET_TIME stStartTime = new NET_TIME();
    public NET_TIME stEndTime = new NET_TIME();
}