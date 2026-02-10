package com.company.NetSDK;

import java.io.Serializable;

public class NET_SPLIT_TOUR_STATUS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emStatus;
    public int nWindow;
    public SDK_SPLIT_WND_SOURCE stuSource;

    public NET_SPLIT_TOUR_STATUS_INFO() {
        this(0);
    }

    public NET_SPLIT_TOUR_STATUS_INFO(int i) {
        this.stuSource = new SDK_SPLIT_WND_SOURCE(i);
    }
}