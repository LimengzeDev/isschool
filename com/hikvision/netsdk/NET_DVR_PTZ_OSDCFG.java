package com.hikvision.netsdk;

public class NET_DVR_PTZ_OSDCFG extends NET_DVR_CONFIG {
    public byte byPositionDisplayFormat;
    public byte byPresetStatus;
    public byte byPtStatus;
    public byte[] byRes = new byte[124];
    public byte byZoomStatus;
}