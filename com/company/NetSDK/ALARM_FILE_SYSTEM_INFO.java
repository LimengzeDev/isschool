package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_FILE_SYSTEM_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nState;
    public byte[] szMountDir = new byte[260];
}