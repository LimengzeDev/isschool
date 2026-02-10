package com.company.NetSDK;

import java.io.Serializable;

public class NET_NETAPP_ACCESSPOINT implements Serializable {
    private static final long serialVersionUID = 1;
    public int nValidAPNum;
    public NET_ACCESSPOINT_INFO[] stuAccessPoints = new NET_ACCESSPOINT_INFO[3];

    public NET_NETAPP_ACCESSPOINT(int i) {
        for (int i2 = 0; i2 < 3; i2++) {
            this.stuAccessPoints[i2] = new NET_ACCESSPOINT_INFO(i);
        }
    }
}