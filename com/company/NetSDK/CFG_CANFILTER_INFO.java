package com.company.NetSDK;

import java.io.Serializable;

public class CFG_CANFILTER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nFilterPIDCount;
    public int nPolicy;
    public int nRequestTimeout;
    public int nResponseTimeout;
    public int nRetFiterPIDCount;
    public int[] pnFilterPID;
}