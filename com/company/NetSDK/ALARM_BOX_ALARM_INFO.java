package com.company.NetSDK;

import java.io.Serializable;
import java.util.Arrays;

public class ALARM_BOX_ALARM_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double dbPTS;
    public int nAction;
    public int nChannelID;
    public int nEventID;
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] szAlarmChannelName = new byte[64];

    public String toString() {
        return "ALARM_BOX_ALARM_INFO{nAction=" + this.nAction + ", nChannelID=" + this.nChannelID + ", dbPTS=" + this.dbPTS + ", stuTime=" + this.stuTime + ", nEventID=" + this.nEventID + ", szAlarmChannelName=" + Arrays.toString(this.szAlarmChannelName) + '}';
    }
}