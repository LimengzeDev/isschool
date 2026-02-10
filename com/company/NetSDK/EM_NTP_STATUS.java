package com.company.NetSDK;

import java.io.Serializable;

public class EM_NTP_STATUS implements Serializable {
    public static final int NET_NTP_STATUS_DISABLE = 1;
    public static final int NET_NTP_STATUS_FAILED = 3;
    public static final int NET_NTP_STATUS_SUCCESSFUL = 2;
    public static final int NET_NTP_STATUS_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}