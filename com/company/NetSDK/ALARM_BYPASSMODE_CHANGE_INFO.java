package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_BYPASSMODE_CHANGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwID;
    public int emDefenceType;
    public int emMode;
    public int emTriggerMode;
    public int nChannelID;
    public int nIsExtend;
    public NET_TIME stuTime = new NET_TIME();
}