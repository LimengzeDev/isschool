package com.company.NetSDK;

import java.io.Serializable;

public class CTRL_RAID_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCapacity;
    public int nCntMem;
    public int nRemainSpace;
    public int nStatus;
    public int nTank;
    public int nType;
    public byte[] szAction = new byte[16];
    public byte[] szName = new byte[16];
    public int[] nMember = new int[32];
}