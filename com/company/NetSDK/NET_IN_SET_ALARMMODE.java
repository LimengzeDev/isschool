package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_ALARMMODE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emArmType;
    public int nAreaNum;
    public byte[] szPwd = new byte[256];
    public int[] arrAreas = new int[8];
}