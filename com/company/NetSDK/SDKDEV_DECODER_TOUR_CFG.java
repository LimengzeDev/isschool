package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_DECODER_TOUR_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCfgNum;
    public SDKDEV_DECODER_TOUR_SINGLE_CFG[] tourCfg = new SDKDEV_DECODER_TOUR_SINGLE_CFG[64];

    public SDKDEV_DECODER_TOUR_CFG() {
        for (int i = 0; i < 64; i++) {
            this.tourCfg[i] = new SDKDEV_DECODER_TOUR_SINGLE_CFG();
        }
    }
}