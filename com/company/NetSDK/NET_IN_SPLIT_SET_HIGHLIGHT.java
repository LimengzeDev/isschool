package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SPLIT_SET_HIGHLIGHT implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bHighLightEn;
    public int nChannel;
    public int nWindow;
    public SDK_COLOR_RGBA stuColor = new SDK_COLOR_RGBA();
}