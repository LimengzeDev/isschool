package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_TRAFFICACCIDENT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public byte bEventAction;
    public byte byImageIndex;
    public int dwSnapFlagMask;
    public int nChannelID;
    public int nEventID;
    public int nObjectNum;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public SDK_MSG_OBJECT[] stuObjectIDs = new SDK_MSG_OBJECT[16];
    public SDK_EVENT_FILE_INFO stuFileInfo = new SDK_EVENT_FILE_INFO();

    public DEV_EVENT_TRAFFICACCIDENT_INFO() {
        for (int i = 0; i < 16; i++) {
            this.stuObjectIDs[i] = new SDK_MSG_OBJECT();
        }
    }
}