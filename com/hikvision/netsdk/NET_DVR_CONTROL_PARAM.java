package com.hikvision.netsdk;

public class NET_DVR_CONTROL_PARAM extends NET_DVR_CONFIG {
    public byte byIndex;
    public int dwControlParam;
    public int dwPlanNo;
    public byte[] sDeviceID = new byte[32];
    public short wChan;
}