package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_FRONTDISCONNET_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAction;
    public int nChannelID;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szIpAddress = new byte[260];
}