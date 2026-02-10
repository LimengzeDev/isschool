package com.company.NetSDK;

import java.io.Serializable;

public class NET_ALARM_FAULT_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_IN_ALARM_FAULT_STATE stuIn = new NET_IN_ALARM_FAULT_STATE();
    public NET_OUT_ALARM_FAULT_STATE stuOut = new NET_OUT_ALARM_FAULT_STATE();
}