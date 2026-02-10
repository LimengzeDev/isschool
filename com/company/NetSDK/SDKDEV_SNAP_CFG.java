package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_SNAP_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public short PicTimeInterval;
    public byte bPicIntervalHour;
    public byte bTimingEnable;
    public SDK_VIDEOENC_OPT[] struSnapEnc = new SDK_VIDEOENC_OPT[2];

    public SDKDEV_SNAP_CFG() {
        for (int i = 0; i < 2; i++) {
            this.struSnapEnc[i] = new SDK_VIDEOENC_OPT();
        }
    }
}