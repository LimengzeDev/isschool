package com.company.NetSDK;

import java.io.Serializable;

public class NET_WM_TOUR_STATUS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emStatus;
    public SDK_MONITORWALL_SCENE stuScene;

    public NET_WM_TOUR_STATUS_INFO(int i, int i2, int i3, int i4, int i5) {
        this.stuScene = new SDK_MONITORWALL_SCENE(i, i2, i3, i4, i5);
    }
}