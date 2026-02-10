package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ACCESS_CTL_USERID_REGISTER implements Serializable {
    private static final long serialVersionUID = 1;
    public int emMethod;
    public int nAction;
    public NET_TIME_EX stuTime = new NET_TIME_EX();
    public byte[] UserID = new byte[16];
    public byte[] szSerialNum = new byte[32];
}