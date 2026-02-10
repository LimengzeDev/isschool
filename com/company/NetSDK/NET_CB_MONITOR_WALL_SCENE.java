package com.company.NetSDK;

import java.io.Serializable;

public class NET_CB_MONITOR_WALL_SCENE implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_MONITORWALL_SCENE stuScene;
    public byte[] szCurrentCollectionName = new byte[32];

    public NET_CB_MONITOR_WALL_SCENE(int i, int i2, int i3, int i4, int i5) {
        this.stuScene = new SDK_MONITORWALL_SCENE(i, i2, i3, i4, i5);
    }
}