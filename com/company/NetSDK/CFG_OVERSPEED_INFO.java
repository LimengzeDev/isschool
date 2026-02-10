package com.company.NetSDK;

import java.io.Serializable;

public class CFG_OVERSPEED_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int[] nSpeedingPercentage = new int[2];
    public byte[] szCode = new byte[16];
    public byte[] szDescription = new byte[64];
}