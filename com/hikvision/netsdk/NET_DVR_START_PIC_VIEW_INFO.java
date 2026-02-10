package com.hikvision.netsdk;

public class NET_DVR_START_PIC_VIEW_INFO extends NET_DVR_CONFIG {
    public byte byChanIndex;
    public byte byFrame;
    public byte[] byRes1 = new byte[12];
    public byte[] byRes2 = new byte[3];
    public byte[] byRes3 = new byte[14];
    public byte bySupportStreamView;
    public int dwDeviceIndex;
    public int dwLayer;
    public int dwResolution;
    public int dwScreenNum;
    public int dwSignalIndex;
}