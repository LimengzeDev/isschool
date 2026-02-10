package com.company.NetSDK;

import java.io.Serializable;

public class CFG_FISHEYE_MODE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nModeType;
    public int nWindowNum;
    public CFG_FISHEYE_WINDOW_INFO[] stuWindwos = new CFG_FISHEYE_WINDOW_INFO[8];

    public CFG_FISHEYE_MODE_INFO() {
        for (int i = 0; i < 8; i++) {
            this.stuWindwos[i] = new CFG_FISHEYE_WINDOW_INFO();
        }
    }
}