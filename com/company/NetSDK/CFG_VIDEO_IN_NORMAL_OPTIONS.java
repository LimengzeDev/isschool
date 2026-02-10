package com.company.NetSDK;

import java.io.Serializable;

public class CFG_VIDEO_IN_NORMAL_OPTIONS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bGainAuto;
    public boolean bIrisAuto;
    public boolean bMirror;
    public byte byAntiFlicker;
    public byte byBacklight;
    public byte byDayNightColor;
    public byte byExposure;
    public byte byExposureMode;
    public byte byFocusMode;
    public byte byGain;
    public byte byGainBlue;
    public byte byGainGreen;
    public byte byGainMax;
    public byte byGainMin;
    public byte byGainRed;
    public byte byGlareInhibition;
    public byte byRotate90;
    public byte byWhiteBalance;
    public byte byWideDynamicRange;
    public float fExposureValue1;
    public float fExposureValue2;
    public float fExternalSyncPhase;
    public CFG_RECT stuBacklightRegion = new CFG_RECT();
}