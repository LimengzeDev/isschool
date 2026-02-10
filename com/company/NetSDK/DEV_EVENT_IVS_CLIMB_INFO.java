package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_IVS_CLIMB_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public byte byImageIndex;
    public int nChannelID;
    public int nDetectLineNum;
    public int nEventID;
    public int nOccurrenceCount;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_MSG_OBJECT stuObject = new SDK_MSG_OBJECT();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public SDK_RESOLUTION_INFO stuResolution = new SDK_RESOLUTION_INFO();
    public SDK_POINT[] DetectLine = new SDK_POINT[20];

    public DEV_EVENT_IVS_CLIMB_INFO() {
        for (int i = 0; i < 20; i++) {
            this.DetectLine[i] = new SDK_POINT();
        }
    }
}