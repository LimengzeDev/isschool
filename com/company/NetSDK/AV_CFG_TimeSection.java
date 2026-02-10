package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_TimeSection implements Serializable {
    private static final long serialVersionUID = 1;
    public int nBeginHour;
    public int nBeginMinute;
    public int nBeginSecond;
    public int nEndHour;
    public int nEndMinute;
    public int nEndSecond;
    public int nMask;
}