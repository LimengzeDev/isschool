package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_AREAARM_MODECHANGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public int emArmState;
    public int emTriggerMode;
    public int emUser;
    public int nAreaIndex;
    public int nEventID;
    public int nID;
}