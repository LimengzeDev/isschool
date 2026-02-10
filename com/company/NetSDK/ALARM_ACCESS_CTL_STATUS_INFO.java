package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ACCESS_CTL_STATUS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emStatus;
    public int nDoor;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szSerialNumber = new byte[256];
}