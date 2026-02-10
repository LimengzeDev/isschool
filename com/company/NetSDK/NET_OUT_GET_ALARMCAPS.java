package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_ALARMCAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAlarmIn;
    public int nAlarmOut;
    public int nRemoteControl;
    public int nSiren;
}