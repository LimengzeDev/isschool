package com.company.NetSDK;

import java.io.Serializable;

public class NET_VIDEOIN_BACKLIGHT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emBlackLightMode;
    public int emBlackMode;
    public int emCfgType;
    public int nGlareInhibition;
    public int nWideDynamicRange;
    public NET_RECT stuBacklightRegion = new NET_RECT();
}