package com.company.NetSDK;

import java.io.Serializable;

public class NET_SET_GPS_STATUS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double dbAltitude;
    public double dbBearing;
    public double dbHDOP;
    public double dbLatitude;
    public double dbLongitude;
    public double dbSpeed;
    public int emAntennasStatus;
    public int emDateSource;
    public int emPositioningResult;
    public int emWorkStatus;
    public int nAlarmCount;
    public int nSatelliteCount;
    public NET_TIME stuLocalTime = new NET_TIME();
    public int[] nAlarmState = new int[128];
    public byte[] byReserved = new byte[1024];
}