package com.hikvision.netsdk;

public class NET_DVR_PU_STREAM_CFG_V41 {
    public byte byStreamMode;
    public byte[] byRes1 = new byte[3];
    public NET_DVR_DEC_STREAM_MODE stuDecStreamMode = new NET_DVR_DEC_STREAM_MODE();
    public byte[] byRes2 = new byte[64];
}