package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_SpliceScreen implements Serializable {
    private static final long serialVersionUID = 1;
    public int nBlockID;
    public byte[] szName = new byte[64];
    public byte[] szWallName = new byte[64];
    public AV_CFG_Rect stuRect = new AV_CFG_Rect();
}