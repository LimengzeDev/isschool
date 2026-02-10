package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_QUEUEDETECTION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public byte byImageIndex;
    public int nChannelID;
    public int nEventID;
    public int nOccurrenceCount;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();
    public SDK_POINT[] stuDetectLine = new SDK_POINT[2];
}