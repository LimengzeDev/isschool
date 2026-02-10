package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SCADA_POINT_LIST_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nList;
    public NET_SCADA_POINT_LIST[] stuList = new NET_SCADA_POINT_LIST[256];

    public NET_OUT_SCADA_POINT_LIST_INFO() {
        for (int i = 0; i < 256; i++) {
            this.stuList[i] = new NET_SCADA_POINT_LIST();
        }
    }
}