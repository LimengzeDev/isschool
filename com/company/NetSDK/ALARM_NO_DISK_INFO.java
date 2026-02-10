package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_NO_DISK_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwAction;
    public NET_TIME stuTime = new NET_TIME();
}