package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_REGULATOR_ABNORMAL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public int nAction;
    public int nChannelID;
    public int nEventID;
    public byte[] szName = new byte[128];
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public byte[] szTypes = new byte[32];
}