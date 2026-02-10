package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_LIGHTATTRIBUTE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nDirectionNum;
    public int nTypeNum;
    public int nYellowTime;
    public byte[][] szLightType = (byte[][]) Array.newInstance(byte.class, 8, 128);
    public byte[][] szDirection = (byte[][]) Array.newInstance(byte.class, 8, 128);
}