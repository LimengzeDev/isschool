package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_SPLIT_SET_RECT implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bDirectable;
    public int nChannel;
    public int nWindowID;
    public SDK_RECT stuRect = new SDK_RECT();
}