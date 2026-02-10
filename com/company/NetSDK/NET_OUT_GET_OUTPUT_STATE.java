package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_OUTPUT_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean[] arrStates = new boolean[72];
    public int nStateRet;
}