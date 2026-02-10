package com.company.NetSDK;

import java.io.Serializable;

public class NET_FIREWARNING_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public float fTemperature;
    public int nDistance;
    public int nPresetId;
    public int nTemperatureUnit;
    public NET_RECT stuBoundingBox = new NET_RECT();
    public GPS_POINT stuGpsPoint = new GPS_POINT();
}