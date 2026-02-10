package com.company.NetSDK;

import java.io.Serializable;

public class DEV_ENCODER_CFG_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bDecodeTour;
    public byte bRemotePTZCtl;
    public byte bTVAdjust;
    public byte byHDAbility;
    public int nChannels;
    public DEV_ENCODER_INFO[] stuDevInfo = new DEV_ENCODER_INFO[128];

    public DEV_ENCODER_CFG_EX() {
        for (int i = 0; i < 128; i++) {
            this.stuDevInfo[i] = new DEV_ENCODER_INFO();
        }
    }
}