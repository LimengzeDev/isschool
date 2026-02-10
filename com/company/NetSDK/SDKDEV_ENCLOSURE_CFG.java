package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_ENCLOSURE_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] bRegion = new byte[8];
    public GPS_POINT[] stPoints = new GPS_POINT[128];
    public byte[] szStationName = new byte[32];
    public int unId;
    public int unPointNum;
    public int unSpeedLimit;
    public int unType;

    public SDKDEV_ENCLOSURE_CFG() {
        for (int i = 0; i < 128; i++) {
            this.stPoints[i] = new GPS_POINT();
        }
    }
}