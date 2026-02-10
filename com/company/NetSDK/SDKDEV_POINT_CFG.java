package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_POINT_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nSupportNum;
    public POINTCFG[] stuPointCfg = new POINTCFG[16];

    public SDKDEV_POINT_CFG() {
        for (int i = 0; i < 16; i++) {
            this.stuPointCfg[i] = new POINTCFG();
        }
    }
}