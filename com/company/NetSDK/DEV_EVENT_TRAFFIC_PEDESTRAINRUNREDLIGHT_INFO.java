package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFIC_PEDESTRAINRUNREDLIGHT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public NET_TIME_EX UTC;
    public byte bEventAction;
    public byte byImageIndex;
    public int dwSnapFlagMask;
    public int nChannelID;
    public int nEventID;
    public int nLane;
    public int nSequence;
    public EVENT_COMM_INFO stCommInfo;
    public SDK_EVENT_FILE_INFO stuFileInfo;
    public SDK_MSG_OBJECT stuObject;
    public SDK_RESOLUTION_INFO stuResolution;
    public byte[] szName;

    public DEV_EVENT_TRAFFIC_PEDESTRAINRUNREDLIGHT_INFO() {
        this.szName = new byte[128];
        this.UTC = new NET_TIME_EX();
        this.stuObject = new SDK_MSG_OBJECT();
        this.stuFileInfo = new SDK_EVENT_FILE_INFO();
        this.stuResolution = new SDK_RESOLUTION_INFO();
        this.stCommInfo = new EVENT_COMM_INFO();
    }

    public DEV_EVENT_TRAFFIC_PEDESTRAINRUNREDLIGHT_INFO(int i) {
        this.szName = new byte[128];
        this.UTC = new NET_TIME_EX();
        this.stuObject = new SDK_MSG_OBJECT();
        this.stuFileInfo = new SDK_EVENT_FILE_INFO();
        this.stuResolution = new SDK_RESOLUTION_INFO();
        this.stCommInfo = new EVENT_COMM_INFO(i);
    }
}