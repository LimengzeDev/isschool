package com.hikvision.netsdk;

public class NET_DVR_AP_INFO_LIST extends NET_DVR_CONFIG {
    public int dwCount;
    public NET_DVR_AP_INFO[] struApInfo = new NET_DVR_AP_INFO[20];

    public NET_DVR_AP_INFO_LIST() {
        for (int i = 0; i < 20; i++) {
            this.struApInfo[i] = new NET_DVR_AP_INFO();
        }
    }
}