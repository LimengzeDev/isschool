package com.hikvision.netsdk;

public class NET_DVR_AREA_MASK_CFG extends NET_DVR_CONFIG {
    public byte byEnable;
    public byte byMaskThick;
    public NET_VCA_RECT[] struRect = new NET_VCA_RECT[8];

    public NET_DVR_AREA_MASK_CFG() {
        for (int i = 0; i < 8; i++) {
            this.struRect[i] = new NET_VCA_RECT();
        }
    }
}