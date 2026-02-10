package com.hikvision.netsdk;

public class NET_DVR_STREAM_MEDIA_SERVER_CFG {
    public byte byTransmitType;
    public byte byValid;
    public short wDevPort;
    public byte[] byRes1 = new byte[3];
    public NET_DVR_IPADDR struDevIP = new NET_DVR_IPADDR();
    public byte[] byRes2 = new byte[69];
}