package com.company.NetSDK;

import java.io.Serializable;

public class SDK_DVR_VIDEOOSD_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_DVR_VIDEOITEM[] StOSDTitleOpt = new SDK_DVR_VIDEOITEM[8];

    public SDK_DVR_VIDEOOSD_CFG() {
        for (int i = 0; i < 8; i++) {
            this.StOSDTitleOpt[i] = new SDK_DVR_VIDEOITEM();
        }
    }
}