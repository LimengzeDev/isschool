package com.company.NetSDK;

import java.io.Serializable;

public class CFG_LOWER_MATRIX_OUTPUT implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSplitMode;
    public int nInputCount;
    public byte[] szName = new byte[128];
    public int[] szInputs = new int[64];
}