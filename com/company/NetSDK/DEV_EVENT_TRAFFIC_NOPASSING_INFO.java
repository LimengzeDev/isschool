package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFIC_NOPASSING_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int PTS;
    public int UTCMS;
    public byte bEventAction;
    public byte byImageIndex;
    public int dwSnapFlagMask;
    public int nChannelID;
    public int nEventID;
    public int nFrameSequence;
    public int nLane;
    public int nMark;
    public int nSequence;
    public int nSource;
    public int nTriggerType;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO stTrafficCar = new DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO();
    public SDK_RESOLUTION_INFO stuResolution = new SDK_RESOLUTION_INFO();
    public SDK_MSG_OBJECT stuObject = new SDK_MSG_OBJECT();
    public SDK_MSG_OBJECT stuVehicle = new SDK_MSG_OBJECT();
    public EVENT_COMM_INFO stCommInfo = new EVENT_COMM_INFO();
}