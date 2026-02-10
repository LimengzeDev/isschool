package com.company.NetSDK;

import java.io.Serializable;

public class CROSSING_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwLatitude;
    public int dwLongitude;
    public byte[] szCrossingID = new byte[32];
    public short wSpeedLimit;
}