package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_LOST_FOCUS_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAlarmChnNum;
    public SDK_LOST_FOCUS_CFG[] stuLostFocus = new SDK_LOST_FOCUS_CFG[16];

    public ALARM_LOST_FOCUS_CFG() {
        for (int i = 0; i < 16; i++) {
            this.stuLostFocus[i] = new SDK_LOST_FOCUS_CFG();
        }
    }
}