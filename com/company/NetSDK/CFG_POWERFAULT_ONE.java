package com.company.NetSDK;

import java.io.Serializable;

public class CFG_POWERFAULT_ONE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public boolean bEncodeBlend;
    public int nDetectionPeriod;
    public CFG_ALARM_MSG_HANDLE stuEventHandler = new CFG_ALARM_MSG_HANDLE();
    public CFG_RECT stuPosition = new CFG_RECT();
}