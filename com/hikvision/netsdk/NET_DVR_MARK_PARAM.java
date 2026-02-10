package com.hikvision.netsdk;

public class NET_DVR_MARK_PARAM {
    public byte byLineWidth;
    public byte byMarkEvent;
    public byte byMarkTool;
    public byte byMouseEvent;
    public NET_DVR_RGB_COLOR struColor = new NET_DVR_RGB_COLOR();
    public NET_DVR_SCREEN_POINT struPoint = new NET_DVR_SCREEN_POINT();
    public byte[] byRes = new byte[4];
}