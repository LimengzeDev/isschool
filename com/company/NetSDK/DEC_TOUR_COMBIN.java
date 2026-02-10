package com.company.NetSDK;

import java.io.Serializable;

public class DEC_TOUR_COMBIN implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] bCombinID = new byte[32];
    public byte[] bCombinState = new byte[32];
    public int nCombinNum;
    public int nTourTime;
}