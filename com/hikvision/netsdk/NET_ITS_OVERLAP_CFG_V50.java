package com.hikvision.netsdk;

public class NET_ITS_OVERLAP_CFG_V50 extends NET_DVR_CONFIG {
    public byte byEnable;
    public byte[] byRes1 = new byte[3];
    public NET_ITS_OVERLAP_ITEM_PARAM_V50 struOverLapItemV50 = new NET_ITS_OVERLAP_ITEM_PARAM_V50();
    public NET_ITS_OVERLAP_INFO_PARAM struOverLapInfo = new NET_ITS_OVERLAP_INFO_PARAM();
    public byte[] byRes = new byte[120];
}