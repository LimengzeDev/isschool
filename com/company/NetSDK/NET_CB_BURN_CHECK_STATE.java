package com.company.NetSDK;

import java.io.Serializable;

public class NET_CB_BURN_CHECK_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bCheckResult;
    public byte byProgress;
    public char[] szType = new char[32];
}