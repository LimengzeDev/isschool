package com.company.NetSDK;

import java.io.Serializable;

public class NET_ALARM_SUBSYSTEM_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int[] emState = new int[256];
    public int nMaxAlarmSubSystem;
}