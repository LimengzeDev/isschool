package com.neutral.netsdk;

public class NET_DVR_HANDLEEXCEPTION_V41 {
    public int dwHandleType;
    public int dwMaxRelAlarmOutChanNum;
    public int[] dwRelAlarmOut = new int[HCNetSDK.MAX_ALARMOUT_V40];
    public byte[] byRes = new byte[64];
}