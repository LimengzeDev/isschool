package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_WANDER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public byte byImageIndex;
    public int dwSnapFlagMask;
    public int nChannelID;
    public int nDetectRegionNum;
    public int nEventID;
    public int nObjectNum;
    public int nOccurrenceCount;
    public int nSourceIndex;
    public int nTrackNum;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public SDK_MSG_OBJECT[] stuObjectIDs = new SDK_MSG_OBJECT[16];
    public SDK_POLY_POINTS[] stuTrackInfo = new SDK_POLY_POINTS[16];
    public SDK_POINT[] DetectRegion = new SDK_POINT[20];
    public byte[] szSourceDevice = new byte[260];

    public DEV_EVENT_WANDER_INFO() {
        for (int i = 0; i < 16; i++) {
            this.stuObjectIDs[i] = new SDK_MSG_OBJECT();
            this.stuTrackInfo[i] = new SDK_POLY_POINTS();
        }
        for (int i2 = 0; i2 < 20; i2++) {
            this.DetectRegion[i2] = new SDK_POINT();
        }
    }
}