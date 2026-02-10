package com.hikvision.netsdk;

public class NET_DVR_SEARCH_EVENT_RET {
    public int dwAlarmInNo;
    public int dwBehaviorChanNo;
    public int dwMotDetNo;
    public int wMajorType;
    public int wMinorType;
    public NET_DVR_TIME struStartTime = new NET_DVR_TIME();
    public NET_DVR_TIME struEndTime = new NET_DVR_TIME();
}