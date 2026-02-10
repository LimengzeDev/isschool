package com.hikvision.netsdk;

public class NET_DVR_SCREEN_CONFIG extends NET_DVR_CONFIG {
    public byte byBlackScreenEnabled;
    public byte byBrightness;
    public byte byContrast;
    public byte[] byReserve = new byte[30];
    public byte byScreenLocked;
    public byte byScreenShowEnabled;
    public byte byVolume;
}