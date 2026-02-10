package com.company.NetSDK;

import java.io.Serializable;

public class NET_CFG_PSTN_ALARM_SERVER implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bNeedReport;
    public byte[] byDestination = new byte[8];
    public int nServerCount;
}