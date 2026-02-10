package com.company.NetSDK;

import java.io.Serializable;

public class NET_CTRL_SET_BYPASS implements Serializable {
    private static final long serialVersionUID = 1;
    public int emMode;
    public int nExtendedCount;
    public int nLocalCount;
    public int[] pnExtended;
    public int[] pnLocal;
    public String szDevPwd;
}