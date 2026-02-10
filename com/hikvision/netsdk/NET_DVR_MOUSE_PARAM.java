package com.hikvision.netsdk;

public class NET_DVR_MOUSE_PARAM {
    public byte byMouseEvent;
    public byte[] byRes1 = new byte[3];
    public NET_DVR_SCREEN_POINT struMousePoint = new NET_DVR_SCREEN_POINT();
    public byte[] byRes2 = new byte[8];
}