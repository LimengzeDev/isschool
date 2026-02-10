package com.company.NetSDK;

import java.io.Serializable;

public class NET_CFG_CASCADE_LIGHT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean[] bEnable = new boolean[16];
    public int nCount;
}