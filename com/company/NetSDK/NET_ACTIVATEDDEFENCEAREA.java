package com.company.NetSDK;

import java.io.Serializable;

public class NET_ACTIVATEDDEFENCEAREA implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAlarmInCount;
    public int nExAlarmInCount;
    public int nRetAlarmInCount;
    public int nRetExAlarmInCount;
    public NET_ACTIVATEDDEFENCEAREA_INFO[] pstuAlarmInDefenceAreaInfo;
    public NET_ACTIVATEDDEFENCEAREA_INFO[] pstuExAlarmInDefenceAreaInfo;
}