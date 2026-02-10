package com.company.NetSDK;

import java.io.Serializable;

public class SDK_SIG_CARWAY_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bDirection;
    public byte bLightColor;
    public byte bSigSequence;
    public byte[] bSnapFlag = new byte[16];
    public byte bType;
    public float fCapTime;
    public float fRedTime;
    public short snCarLength;
    public short snSpeed;
}