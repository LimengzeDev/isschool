package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_CAMERA_MOVE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] alarmChannels = new byte[32];
    public int nChannelNum;
}