package com.hikvision.netsdk;

public class NET_DVR_ALARMHOST_ENABLECFG extends NET_DVR_CONFIG {
    public byte bySerialPurpose;
    public byte[] byAudioOutEnable = new byte[32];
    public byte[] byElectroLockEnable = new byte[32];
    public byte[] byMobileGateEnable = new byte[32];
    public byte[] bySirenEnable = new byte[8];
    public byte[] byRes = new byte[63];
}