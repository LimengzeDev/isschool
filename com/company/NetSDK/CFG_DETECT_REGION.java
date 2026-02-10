package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_DETECT_REGION implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMotionCol;
    public int nMotionRow;
    public int nRegionID;
    public int nSenseLevel;
    public int nThreshold;
    public byte[] szRegionName = new byte[64];
    public byte[][] byRegion = (byte[][]) Array.newInstance(byte.class, 32, 32);
}