package com.company.NetSDK;

import java.io.Serializable;

public class CFG_LIGHT_GLOBAL implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean[] bLightEnable = new boolean[16];
    public int nLightGlobalCount;
}