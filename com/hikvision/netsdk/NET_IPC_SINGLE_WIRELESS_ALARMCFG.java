package com.hikvision.netsdk;

public class NET_IPC_SINGLE_WIRELESS_ALARMCFG {
    public byte byAlarmHandle;
    public byte byID;
    public byte[] byAlarmName = new byte[32];
    public NET_DVR_HANDLEEXCEPTION_V30 struAlarmHandleType = new NET_DVR_HANDLEEXCEPTION_V30();
    public byte[] byRelRecordChan = new byte[64];
}