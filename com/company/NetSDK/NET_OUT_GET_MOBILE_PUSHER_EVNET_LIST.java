package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_MOBILE_PUSHER_EVNET_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxEventlistNum;
    public int nRetEventlistNum;
    public NET_MOBILE_PUSHER_EVNET_LIST_INFO[] pMobilePusherEventlist;

    public NET_OUT_GET_MOBILE_PUSHER_EVNET_LIST(int i) {
        this.nMaxEventlistNum = i;
        this.pMobilePusherEventlist = new NET_MOBILE_PUSHER_EVNET_LIST_INFO[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pMobilePusherEventlist[i2] = new NET_MOBILE_PUSHER_EVNET_LIST_INFO();
        }
    }
}