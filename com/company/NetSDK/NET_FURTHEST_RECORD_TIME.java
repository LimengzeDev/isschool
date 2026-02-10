package com.company.NetSDK;

import java.io.Serializable;

public class NET_FURTHEST_RECORD_TIME implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwFurthestTimeAllSize;
    public int nChnCount;
    public NET_TIME[] pStuFurthestTimeAll;
    public NET_TIME[] stuFurthestTime = new NET_TIME[16];
    public byte[] bReserved = new byte[376];

    public NET_FURTHEST_RECORD_TIME(int i) {
        this.nChnCount = i;
        for (int i2 = 0; i2 < 16; i2++) {
            this.stuFurthestTime[i2] = new NET_TIME();
        }
        this.pStuFurthestTimeAll = new NET_TIME[this.nChnCount];
        for (int i3 = 0; i3 < this.nChnCount; i3++) {
            this.pStuFurthestTimeAll[i3] = new NET_TIME();
        }
    }
}