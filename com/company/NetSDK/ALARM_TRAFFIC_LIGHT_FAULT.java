package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_TRAFFIC_LIGHT_FAULT implements Serializable {
    private static final long serialVersionUID = 1;
    public int nInfoNumber;
    public NET_TIME stTime = new NET_TIME();
    public LIGHT_INFO[] stLightInfo = new LIGHT_INFO[8];

    public ALARM_TRAFFIC_LIGHT_FAULT() {
        for (int i = 0; i < 8; i++) {
            this.stLightInfo[i] = new LIGHT_INFO();
        }
    }
}