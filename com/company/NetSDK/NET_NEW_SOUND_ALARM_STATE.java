package com.company.NetSDK;

import java.io.Serializable;

public class NET_NEW_SOUND_ALARM_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int alarmType;
    public byte byState;
    public int channel;
    public int volume;
}