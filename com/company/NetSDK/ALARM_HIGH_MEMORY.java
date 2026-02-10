package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_HIGH_MEMORY implements Serializable {
    private static final long serialVersionUID = 1;
    public int ActionType;
    public int nUsed;
    public NET_TIME stuTime = new NET_TIME();
}