package com.hikvision.netsdk;

public class NET_DVR_ALARMINFO extends NET_DVR_BASE_ALARM {
    public int dwAlarmInputNumber;
    public int dwAlarmType;
    public int[] dwAlarmOutputNumber = new int[4];
    public int[] dwAlarmRelateChannel = new int[16];
    public int[] dwChannel = new int[16];
    public int[] dwDiskNumber = new int[16];
}