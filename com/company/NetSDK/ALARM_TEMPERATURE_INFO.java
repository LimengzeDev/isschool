package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_TEMPERATURE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public float fTemperature;
    public int nAction;
    public int nChannelID;
    public byte[] szSensorName = new byte[64];
    public NET_TIME stTime = new NET_TIME();
}