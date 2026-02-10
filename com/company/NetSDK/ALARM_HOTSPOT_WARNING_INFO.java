package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_HOTSPOT_WARNING_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public float fHotSpotValue;
    public int nAction;
    public int nChannelID;
    public int nTemperatureUnit;
    public SDK_POINT stuCoordinate = new SDK_POINT();
}