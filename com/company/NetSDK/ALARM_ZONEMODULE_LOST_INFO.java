package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ZONEMODULE_LOST_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public int[] arrZones = new int[72];
    public boolean bOnLine;
    public int emType;
    public int nEventID;
    public int nZones;
}