package com.company.NetSDK;

import java.io.Serializable;

public class NET_ACCESSPOINT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAccessPointName;
    public int nValidPatternNum;
    public NET_AP_WORKPATTERN[] stuWorkPattern = new NET_AP_WORKPATTERN[2];

    public NET_ACCESSPOINT_INFO(int i) {
        for (int i2 = 0; i2 < 2; i2++) {
            this.stuWorkPattern[i2] = new NET_AP_WORKPATTERN(i);
        }
    }
}