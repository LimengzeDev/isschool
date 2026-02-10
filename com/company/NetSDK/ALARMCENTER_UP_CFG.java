package com.company.NetSDK;

import java.io.Serializable;

public class ALARMCENTER_UP_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byEnable;
    public int nByTimeEn;
    public int nUploadDay;
    public int nUploadHour;
    public byte[] sHostIPAddr = new byte[16];
    public short wHostPort;
}