package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ACCESS_FACTORY_RESET_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] szSmartLockSN = new byte[32];
}