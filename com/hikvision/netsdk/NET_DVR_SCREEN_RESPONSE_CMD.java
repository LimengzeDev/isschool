package com.hikvision.netsdk;

public class NET_DVR_SCREEN_RESPONSE_CMD extends NET_DVR_CONFIG {
    public byte byResponseCmd;
    public byte[] byRes1 = new byte[3];
    public NET_DVR_SCREEN_RESPONSE_PARAM struResonseParam = new NET_DVR_SCREEN_RESPONSE_PARAM();
    public byte[] byRes2 = new byte[16];
}