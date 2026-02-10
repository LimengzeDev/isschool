package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_CIDEVENT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szCID = new byte[32];
}