package com.company.NetSDK;

import java.io.Serializable;

public class CFG_ALARMOUT_LATCH implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nAlarmOutLatchMax;
    public int nAlarmOutLatchMin;
}