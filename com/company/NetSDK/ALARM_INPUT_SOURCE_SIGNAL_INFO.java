package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_INPUT_SOURCE_SIGNAL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAction;
    public int nChannelID;
    public NET_TIME stuTime = new NET_TIME();
}