package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_DISK_FLUX implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwAction;
    public int dwDataFlux;
    public NET_TIME stuTime = new NET_TIME();
}