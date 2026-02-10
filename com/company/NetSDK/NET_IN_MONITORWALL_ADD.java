package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_MONITORWALL_ADD implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_MONITORWALL stuMonitorWall;

    public NET_IN_MONITORWALL_ADD(int i, int i2) {
        this.stuMonitorWall = new SDK_MONITORWALL(i, i2);
    }
}