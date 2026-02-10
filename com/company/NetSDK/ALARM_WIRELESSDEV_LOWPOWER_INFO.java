package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_WIRELESSDEV_LOWPOWER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emResult;
    public int emType;
    public float fPercent;
    public int nId;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szSN = new byte[32];
}