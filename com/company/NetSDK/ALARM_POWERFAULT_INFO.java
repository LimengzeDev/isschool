package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_POWERFAULT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emPowerFaultEvent;
    public int emPowerType;
    public int nAction;
    public NET_TIME stuTime = new NET_TIME();
}