package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ZONEOPEN_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAction;
    public int nAreaNum;
    public int nChannelID;
    public int nEventID;
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public byte[] szName = new byte[128];
    public int[] arrAreas = new int[8];
}