package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFIC_PARKING_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public boolean bIsExistAlarmRecord;
    public byte byImageIndex;
    public int dwAlarmRecordSize;
    public int dwSnapFlagMask;
    public int nAlarmIntervalTime;
    public int nChannelID;
    public int nDetectRegionNum;
    public int nEventID;
    public int nLane;
    public int nParkingAllowedTime;
    public int nSequence;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_MSG_OBJECT stuObject = new SDK_MSG_OBJECT();
    public SDK_MSG_OBJECT stuVehicle = new SDK_MSG_OBJECT();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public NET_TIME_EX stuStartParkingTime = new NET_TIME_EX();
    public SDK_POINT[] DetectRegion = new SDK_POINT[20];
    public SDK_RESOLUTION_INFO stuResolution = new SDK_RESOLUTION_INFO();
    public byte[] szAlarmRecordPath = new byte[256];
    public byte[] szFTPPath = new byte[256];
    public DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO stTrafficCar = new DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO();
    public EVENT_COMM_INFO stCommInfo = new EVENT_COMM_INFO();

    public DEV_EVENT_TRAFFIC_PARKING_INFO() {
        for (int i = 0; i < 20; i++) {
            this.DetectRegion[i] = new SDK_POINT();
        }
    }
}