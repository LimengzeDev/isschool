package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_FDDI_ALARM implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] bAlarm = new byte[256];
    public int nFDDINum;
}