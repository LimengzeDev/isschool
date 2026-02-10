package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_FAN_SPEED implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwAction;
    public int dwCurrent;
    public int dwIndex;
    public byte[] szName = new byte[64];
    public NET_TIME stuTime = new NET_TIME();
}