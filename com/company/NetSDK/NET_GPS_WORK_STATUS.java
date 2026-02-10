package com.company.NetSDK;

import java.io.Serializable;

public class NET_GPS_WORK_STATUS implements Serializable {
    public static final int EM_DIFFERENTIAL_POSITIONING = 3;
    public static final int EM_EVALUATING = 5;
    public static final int EM_INVALID_PPS = 4;
    public static final int EM_NO_DIFFERENTIAL_POSITIONING = 2;
    public static final int EM_NO_POSITIONING = 1;
    public static final int EM_WORK_STATE_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}