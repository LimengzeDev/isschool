package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_SMOKE_SENSOR implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byHighTemperature;
    public byte bySmoke;
    public int nChannel;
    public NET_TIME stuCurTime = new NET_TIME();
}