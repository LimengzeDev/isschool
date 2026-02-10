package com.hikvision.netsdk;

public class NET_DVR_PICTURECFG extends NET_DVR_CONFIG {
    public byte bySequence;
    public byte byUseType;
    public int dwVideoWallNo;
    public NET_DVR_BASEMAP_CFG struBasemapCfg = new NET_DVR_BASEMAP_CFG();
    public byte[] sPicName = new byte[32];
}