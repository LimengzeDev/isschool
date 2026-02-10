package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_PLAY_BACK_BY_TIME_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fDownLoadPosCallBack cbDownLoadPos;
    public CB_fDataCallBack fDownLoadDataCallBack;
    public int nEventInfoCount;
    public int nPlayDirection;
    public int nWaittime;
    public EVENT_INFO[] pstuEventInfo;
    public NET_TIME stStartTime = new NET_TIME();
    public NET_TIME stStopTime = new NET_TIME();

    public NET_IN_PLAY_BACK_BY_TIME_INFO(int i) {
        this.nEventInfoCount = i;
        this.pstuEventInfo = new EVENT_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuEventInfo[i2] = new EVENT_INFO();
        }
    }
}