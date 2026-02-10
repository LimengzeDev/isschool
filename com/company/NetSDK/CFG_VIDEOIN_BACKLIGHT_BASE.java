package com.company.NetSDK;

import java.io.Serializable;

public class CFG_VIDEOIN_BACKLIGHT_BASE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emBacklightMode;
    public int emInitensityMode;
    public int emMode;
    public int nGlareInhibition;
    public int nIntensity;
    public int nWideDynamicRange;
    public CFG_RECT stuBacklightRegion = new CFG_RECT();
}