package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_STATUS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emDevType;
    public int nDevInfoNum;
    public NET_SCADA_DEV_INFO[] stuDevInfo = new NET_SCADA_DEV_INFO[128];

    public NET_SCADA_STATUS_INFO() {
        for (int i = 0; i < 128; i++) {
            this.stuDevInfo[i] = new NET_SCADA_DEV_INFO();
        }
    }
}