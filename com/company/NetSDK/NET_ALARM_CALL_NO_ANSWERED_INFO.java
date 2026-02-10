package com.company.NetSDK;

import java.io.Serializable;

public class NET_ALARM_CALL_NO_ANSWERED_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAction;
    public int nChannelID;
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] szCallID = new byte[64];
}