package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_STREAM_CFG_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abIndivResolution;
    public int dwEncodeModeMask;
    public int nAudioCompressionTypeNum;
    public int nCifPFrameMaxSize;
    public int nCifPFrameMinSize;
    public int nFPSMax;
    public int nH264ProfileRankNum;
    public int nMaxBitRateOptions;
    public int nMinBitRateOptions;
    public int nResolutionTypeNum;
    public int[] nAudioCompressionTypes = new int[64];
    public SDK_RESOLUTION_INFO[] stuResolutionTypes = new SDK_RESOLUTION_INFO[64];
    public int[] nResolutionFPSMax = new int[64];
    public byte[] bH264ProfileRank = new byte[4];
    public SDK_RESOLUTION_INFO[][] stuIndivResolutionTypes = (SDK_RESOLUTION_INFO[][]) Array.newInstance(SDK_RESOLUTION_INFO.class, 16, 64);
    public int[] nIndivResolutionNums = new int[16];

    public NET_STREAM_CFG_CAPS() {
        for (int i = 0; i < 64; i++) {
            this.stuResolutionTypes[i] = new SDK_RESOLUTION_INFO();
        }
        for (int i2 = 0; i2 < 16; i2++) {
            for (int i3 = 0; i3 < 64; i3++) {
                this.stuIndivResolutionTypes[i2][i3] = new SDK_RESOLUTION_INFO();
            }
        }
    }
}