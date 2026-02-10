package com.company.NetSDK;

import java.io.Serializable;

public class SDK_ENCODE_WIDGET implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bExtFuncMask;
    public byte bShow;
    public SDK_RECT rcRect = new SDK_RECT();
    public int rgbaBackground;
    public int rgbaFrontground;
}