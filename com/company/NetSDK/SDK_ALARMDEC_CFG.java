package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDK_ALARMDEC_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int dwAddr;
    public int nMsgHandleNum;
    public int nOutSlotNum;
    public int[] dwOutSlots = new int[16];
    public SDK_TSECT[][] stSect = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 7, 6);
    public SDK_MSG_HANDLE[] struHandle = new SDK_MSG_HANDLE[16];

    public SDK_ALARMDEC_CFG() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stSect[i][i2] = new SDK_TSECT();
            }
        }
        for (int i3 = 0; i3 < 16; i3++) {
            this.struHandle[i3] = new SDK_MSG_HANDLE();
        }
    }
}