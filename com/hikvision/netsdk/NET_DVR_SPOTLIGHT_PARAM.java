package com.hikvision.netsdk;

public class NET_DVR_SPOTLIGHT_PARAM {
    public byte byCmd;
    public int dwRadius;
    public byte[] byRes1 = new byte[3];
    public NET_DVR_SCREEN_POINT struPoint = new NET_DVR_SCREEN_POINT();
    public byte[] byRes2 = new byte[4];
}