package com.hikvision.netsdk;

public class NET_DVR_ALARMHOST_MAIN_STATUS extends NET_DVR_CONFIG {
    public byte[] bySetupAlarmStatus = new byte[512];
    public byte[] byAlarmInStatus = new byte[512];
    public byte[] byAlarmOutStatus = new byte[512];
    public byte[] byBypassStatus = new byte[512];
    public byte[] bySubSystemGuardStatus = new byte[32];
    public byte[] byAlarmInFaultStatus = new byte[512];
    public byte[] byRes = new byte[56];
}