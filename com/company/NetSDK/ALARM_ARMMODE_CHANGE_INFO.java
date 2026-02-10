package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ARMMODE_CHANGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int bArm;
    public int dwID;
    public int emSceneMode;
    public int emTriggerMode;
    public NET_TIME stuTime = new NET_TIME();
}