package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_WM_POWER_CTRL implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bPowerOn;
    public int nMonitorWallID;
    public int nTVID;
    public String pszBlockID;
}