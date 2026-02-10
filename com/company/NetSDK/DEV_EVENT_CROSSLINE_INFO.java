package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_CROSSLINE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bDirection;
    public byte bEventAction;
    public byte byImageIndex;
    public int dwSnapFlagMask;
    public int nChannelID;
    public int nDetectLineNum;
    public int nEventID;
    public int nOccurrenceCount;
    public int nSourceIndex;
    public int nTrackLineNum;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_MSG_OBJECT stuObject = new SDK_MSG_OBJECT();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public SDK_POINT[] DetectLine = new SDK_POINT[20];
    public SDK_POINT[] TrackLine = new SDK_POINT[20];
    public byte[] szSourceDevice = new byte[260];
    public EVENT_INTELLI_COMM_INFO stuIntelliCommInfo = new EVENT_INTELLI_COMM_INFO();
    public NET_EXTENSION_INFO stuExtensionInfo = new NET_EXTENSION_INFO();

    public DEV_EVENT_CROSSLINE_INFO() {
        for (int i = 0; i < 20; i++) {
            this.DetectLine[i] = new SDK_POINT();
        }
        for (int i2 = 0; i2 < 20; i2++) {
            this.TrackLine[i2] = new SDK_POINT();
        }
    }
}