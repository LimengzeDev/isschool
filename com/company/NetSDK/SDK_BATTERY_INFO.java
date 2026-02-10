package com.company.NetSDK;

import java.io.Serializable;

public class SDK_BATTERY_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bCharging;
    public int emExistState;
    public int emState;
    public int nPercent;
}