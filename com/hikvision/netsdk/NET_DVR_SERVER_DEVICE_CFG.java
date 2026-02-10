package com.hikvision.netsdk;

public class NET_DVR_SERVER_DEVICE_CFG {
    public byte byDeviceID;
    public byte byDeviceType;
    public byte byLockNum;
    public byte[] byDeviceName = new byte[32];
    public byte[] byRes = new byte[5];
}