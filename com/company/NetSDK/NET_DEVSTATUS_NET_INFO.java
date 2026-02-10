package com.company.NetSDK;

import java.io.Serializable;

public class NET_DEVSTATUS_NET_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emEthState;
    public int n3Gflux;
    public int n3GfluxByTime;
    public int nCellulIntensity;
    public int nCellulSignal;
    public int nWifiIntensity;
    public int nWifiSignal;
}