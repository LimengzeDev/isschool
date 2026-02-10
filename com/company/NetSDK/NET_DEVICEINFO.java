package com.company.NetSDK;

import java.io.Serializable;

public class NET_DEVICEINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byAlarmInPortNum;
    public byte byAlarmOutPortNum;
    public byte byChanNum;
    public byte byDVRType;
    public byte byDiskNum;
    public byte[] sSerialNumber = new byte[48];
}