package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_VIDEO_MATRIX_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMatrixNum;
    public SDK_VIDEOGROUP_CFG[] struVideoGroup = new SDK_VIDEOGROUP_CFG[16];

    public SDKDEV_VIDEO_MATRIX_CFG() {
        for (int i = 0; i < 16; i++) {
            this.struVideoGroup[i] = new SDK_VIDEOGROUP_CFG();
        }
    }
}