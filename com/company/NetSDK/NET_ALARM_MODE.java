package com.company.NetSDK;

import java.io.Serializable;

public class NET_ALARM_MODE implements Serializable {
    public static final int NET_ALARM_MODE_ARMING = 1;
    public static final int NET_ALARM_MODE_DISARMING = 0;
    public static final int NET_ALARM_MODE_FORCEON = 2;
    public static final int NET_ALARM_MODE_UNKNOWN = -1;
    private static final long serialVersionUID = 1;
}