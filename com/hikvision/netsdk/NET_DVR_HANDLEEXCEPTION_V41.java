package com.hikvision.netsdk;

public class NET_DVR_HANDLEEXCEPTION_V41 {
    public int dwHandleType;
    public int dwMaxRelAlarmOutChanNum;
    public int[] dwRelAlarmOut = new int[4128];
    public byte[] byRes = new byte[64];
}