package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DEJITTER_RANGE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nDejitterMax;
    public int nDejitterMin;
}