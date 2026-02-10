package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_SCADA_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nDevStatusNum;
    public NET_SCADA_STATUS_INFO[] stuStatusInfo = new NET_SCADA_STATUS_INFO[64];

    public NET_OUT_GET_SCADA_STATUS() {
        for (int i = 0; i < 64; i++) {
            this.stuStatusInfo[i] = new NET_SCADA_STATUS_INFO();
        }
    }
}