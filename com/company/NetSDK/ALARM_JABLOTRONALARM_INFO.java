package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_JABLOTRONALARM_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAlarmType;
    public int nAction;
    public int nChannelID;
    public int nDefenceZone;
    public byte[] szName = new byte[128];
    public HMS_TIME stuTime = new HMS_TIME();
}