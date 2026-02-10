package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_AIO_APP_CONFIG_EVENT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] szAddress = new byte[256];
}