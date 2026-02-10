package com.company.NetSDK;

import java.io.Serializable;

public class DEC_COMBIN_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] bDisChn = new byte[16];
    public int nCombinID;
    public int nSplitType;
}