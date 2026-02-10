package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_DEFENCE_STATE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int[] anDefenceState = new int[128];
    public int nDefenceNum;
}