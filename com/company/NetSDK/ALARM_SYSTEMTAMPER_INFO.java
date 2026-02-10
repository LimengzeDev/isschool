package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_SYSTEMTAMPER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public int nAction;
    public int nEventID;
}