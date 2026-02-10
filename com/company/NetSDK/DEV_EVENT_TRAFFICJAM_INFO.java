package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFICJAM_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public byte bJamLenght;
    public byte byImageIndex;
    public int dwSnapFlagMask;
    public int nAlarmIntervalTime;
    public int nChannelID;
    public int nEventID;
    public int nJamRealLength;
    public int nLane;
    public int nSequence;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public NET_TIME_EX stuStartJamTime = new NET_TIME_EX();
    public SDK_RESOLUTION_INFO stuResolution = new SDK_RESOLUTION_INFO();
    public DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO stTrafficCar = new DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO();
    public EVENT_COMM_INFO stCommInfo = new EVENT_COMM_INFO();
}