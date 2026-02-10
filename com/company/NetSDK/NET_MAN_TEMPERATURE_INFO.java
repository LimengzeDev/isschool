package com.company.NetSDK;

import java.io.Serializable;

public class NET_MAN_TEMPERATURE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bIsOverTemperature;
    public int emTemperatureUnit;
    public float fCurrentTemperature;
}