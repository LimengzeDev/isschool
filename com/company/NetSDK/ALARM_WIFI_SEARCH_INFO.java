package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_WIFI_SEARCH_INFO implements Serializable {
    private static final long serialVersionUID = 1432723142127848752L;
    public boolean bGPSinfo;
    public int nChannel;
    public int nWifiNum;
    public NET_WIFI_DEV_INFO[] stuWifi = new NET_WIFI_DEV_INFO[1024];
    public NET_WIFI_BASIC_INFO stuWifiBasiInfo = new NET_WIFI_BASIC_INFO();
    public NET_WIFI_GPS_INFO stuWifiGPSInfo = new NET_WIFI_GPS_INFO();

    public ALARM_WIFI_SEARCH_INFO() {
        for (int i = 0; i < 1024; i++) {
            this.stuWifi[i] = new NET_WIFI_DEV_INFO();
        }
    }
}