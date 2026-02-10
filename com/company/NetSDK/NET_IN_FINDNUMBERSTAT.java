package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_FINDNUMBERSTAT implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelID;
    public int nGranularityType;
    public int nWaittime;
    public NET_TIME stStartTime = new NET_TIME();
    public NET_TIME stEndTime = new NET_TIME();
}