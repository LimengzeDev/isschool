package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_LE_HEADDETECTION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public int nAction;
    public int nChannelID;
    public int nEventID;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
}