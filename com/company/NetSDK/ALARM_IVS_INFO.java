package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_IVS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelID;
    public int nState;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szType = new byte[260];
}