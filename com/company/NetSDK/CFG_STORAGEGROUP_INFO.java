package com.company.NetSDK;

import java.io.Serializable;

public class CFG_STORAGEGROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] byDisks;
    public int nBufSize;
    public int nDiskNum;
    public int nGoupIndex;
    public byte[] szGroupName = new byte[32];

    public CFG_STORAGEGROUP_INFO(int i) {
        this.nBufSize = i;
        this.byDisks = new byte[i];
    }
}