package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_BYPASSMODE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emType;
    public int nZoneNum;
    public byte[] szPwd = new byte[256];
    public int[] arrZones = new int[72];
}