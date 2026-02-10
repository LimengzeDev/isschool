package com.company.NetSDK;

import java.io.Serializable;

public class CFG_MOTION_WINDOW implements Serializable {
    private static final long serialVersionUID = 1;
    public int nSensitive;
    public int nThreshold;
    public CFG_RECT stuWindow = new CFG_RECT();
}