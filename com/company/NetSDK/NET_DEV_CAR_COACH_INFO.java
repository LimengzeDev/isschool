package com.company.NetSDK;

import java.io.Serializable;

public class NET_DEV_CAR_COACH_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szCarNo = new byte[20];
    public byte[] szCoachNo = new byte[12];
}