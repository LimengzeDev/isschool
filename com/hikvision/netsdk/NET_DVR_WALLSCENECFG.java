package com.hikvision.netsdk;

public class NET_DVR_WALLSCENECFG extends NET_DVR_CONFIG {
    public byte byEnable;
    public short bySceneIndex;
    public byte[] sSceneName = new byte[32];
}