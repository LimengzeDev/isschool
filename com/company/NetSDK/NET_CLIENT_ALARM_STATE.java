package com.company.NetSDK;

import java.io.Serializable;

public class NET_CLIENT_ALARM_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int alarminputcount;
    public int[] dwAlarmState = new int[64];
}