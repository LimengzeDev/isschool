package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SPLIT_GET_TOUR_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxStatusCount;
    public int nRetStatusCount;
    public NET_WINDOW_TOUR_STATUS_INFO[] pstuStatus;

    public NET_OUT_SPLIT_GET_TOUR_STATUS(int i) {
        this.nMaxStatusCount = i;
        this.pstuStatus = new NET_WINDOW_TOUR_STATUS_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuStatus[i2] = new NET_WINDOW_TOUR_STATUS_INFO();
        }
    }
}