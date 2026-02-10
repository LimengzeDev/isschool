package com.company.NetSDK;

import java.io.Serializable;

public class NET_MOBILE_PUSHER_EVNET_LIST_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCount;
    public NET_MOBILE_PUSHER_EVNET[] stuMobilePusherEvent = new NET_MOBILE_PUSHER_EVNET[1024];

    public NET_MOBILE_PUSHER_EVNET_LIST_INFO() {
        for (int i = 0; i < 1024; i++) {
            this.stuMobilePusherEvent[i] = new NET_MOBILE_PUSHER_EVNET();
        }
    }
}