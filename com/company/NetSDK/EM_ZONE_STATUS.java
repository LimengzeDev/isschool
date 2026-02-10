package com.company.NetSDK;

import java.io.Serializable;

public class EM_ZONE_STATUS implements Serializable {
    public static final int EM_ZONE_STATUS_ALARM = 1;
    public static final int EM_ZONE_STATUS_MASK = 3;
    public static final int EM_ZONE_STATUS_SHORT = 4;
    public static final int EM_ZONE_STATUS_TAMPER = 2;
    public static final int EM_ZONE_STATUS_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}