package com.company.NetSDK;

import java.io.Serializable;

public class SDK_DSP_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nItemNum;
    public SDK_DSP_CFG_ITEM[] stuDspCfgItem = new SDK_DSP_CFG_ITEM[32];

    public SDK_DSP_CFG() {
        for (int i = 0; i < 32; i++) {
            this.stuDspCfgItem[i] = new SDK_DSP_CFG_ITEM();
        }
    }
}