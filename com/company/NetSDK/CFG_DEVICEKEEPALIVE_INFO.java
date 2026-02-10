package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DEVICEKEEPALIVE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nFailTimes;
    public int nInterval;
    public int nWaitBootTime;
}