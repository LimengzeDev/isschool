package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_PATIENTDETECTION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bEventAction;
    public int emDetectionType;
    public NET_TIME stuTime = new NET_TIME();
    public byte[] byReserved = new byte[256];
}