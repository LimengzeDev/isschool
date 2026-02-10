package com.company.NetSDK;

import java.io.Serializable;

public class SDK_VIDEOENC_OPT implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bAudioOverlay;
    public byte bH264ProfileRank;
    public byte bIFrameInterval;
    public byte bScanMode;
    public byte byAudioEnable;
    public byte byBitRateControl;
    public byte byEncodeMode;
    public byte byFramesPerSec;
    public byte byImageQlty;
    public byte byImageQltyType;
    public byte byImageSize;
    public byte byVideoEnable;
    public int nChannels;
    public int nSamplesPerSec;
    public int wBitsPerSample;
    public byte wFormatTag;
    public int wLimitStream;
}