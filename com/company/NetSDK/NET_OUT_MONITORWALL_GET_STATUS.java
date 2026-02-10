package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_MONITORWALL_GET_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public int emMatrixStatus;
    public NET_MONITORWALL_STATUS_INFO stuStatusInfo = new NET_MONITORWALL_STATUS_INFO();
}