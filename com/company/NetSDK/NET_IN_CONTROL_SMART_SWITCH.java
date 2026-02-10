package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_CONTROL_SMART_SWITCH implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nDelayTime;
    public byte[] szSerialNumber = new byte[32];
}