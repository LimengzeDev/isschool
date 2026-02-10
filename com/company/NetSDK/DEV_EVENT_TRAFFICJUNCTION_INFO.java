package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFICJUNCTION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public byte byDirection;
    public byte byImageIndex;
    public byte byLightState;
    public int dwBreakingRule;
    public int dwRetCardNumber;
    public int dwSnapFlagMask;
    public int nChannelID;
    public int nEventID;
    public int nLane;
    public int nSequence;
    public int nSpeed;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_MSG_OBJECT stuObject = new SDK_MSG_OBJECT();
    public NET_TIME_EX RedLightUTC = new NET_TIME_EX();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public SDK_MSG_OBJECT stuVehicle = new SDK_MSG_OBJECT();
    public SDK_RESOLUTION_INFO stuResolution = new SDK_RESOLUTION_INFO();
    public byte[] szRecordFile = new byte[128];
    public DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO stTrafficCar = new DEV_EVENT_TRAFFIC_TRAFFICCAR_INFO();
    public EVENT_CARD_INFO[] stuCardInfo = new EVENT_CARD_INFO[16];

    public DEV_EVENT_TRAFFICJUNCTION_INFO() {
        for (int i = 0; i < 16; i++) {
            this.stuCardInfo[i] = new EVENT_CARD_INFO();
        }
    }
}