package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SCADA_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPointInfoNum;
    public NET_SCADA_POINT_INFO[] stuPointInfo = new NET_SCADA_POINT_INFO[8];

    public NET_OUT_SCADA_INFO() {
        for (int i = 0; i < 8; i++) {
            this.stuPointInfo[i] = new NET_SCADA_POINT_INFO();
        }
    }
}