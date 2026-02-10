package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DOOROPEN_TIMESECTION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emDoorOpenMethod;
    public CFG_TIME_PERIOD stuTime = new CFG_TIME_PERIOD();
}