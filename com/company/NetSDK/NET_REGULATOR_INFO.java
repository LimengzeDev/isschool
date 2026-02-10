package com.company.NetSDK;

import java.io.Serializable;

public class NET_REGULATOR_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nDiffTemperature;
    public int nDistance;
    public int nEmissivity;
    public int nHeight;
    public int nTemperature;
    public NET_RECT stRect = new NET_RECT();
}