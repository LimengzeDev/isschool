package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDK_MONITORWALL_BLOCK implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxOutputCount;
    public int nRetOutputCount;
    public int nSingleOutputHeight;
    public int nSingleOutputWidth;
    public SDK_MONITORWALL_OUTPUT[] pstuOutputs;
    public byte[] szName = new byte[128];
    public byte[] szCompositeID = new byte[128];
    public byte[] szControlID = new byte[128];
    public SDK_RECT stuRect = new SDK_RECT();
    public SDK_TSECT[][] stuPowerSchedule = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 8, 6);

    public SDK_MONITORWALL_BLOCK(int i) {
        for (int i2 = 0; i2 < 8; i2++) {
            for (int i3 = 0; i3 < 6; i3++) {
                this.stuPowerSchedule[i2][i3] = new SDK_TSECT();
            }
        }
        this.nMaxOutputCount = i;
        this.pstuOutputs = new SDK_MONITORWALL_OUTPUT[i];
        for (int i4 = 0; i4 < i; i4++) {
            this.pstuOutputs[i4] = new SDK_MONITORWALL_OUTPUT();
        }
    }
}