package com.company.NetSDK;

import java.io.Serializable;

public class NET_MOBILE_PUSHER_EVNET implements Serializable {
    private static final long serialVersionUID = 1;
    public int emPushByGroupType;
    public int nEventType;
    public byte[] szCode = new byte[64];
}