package com.company.NetSDK;

import java.io.Serializable;

public class CFG_RECORDTOGROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nChannelID;
    public int nGroupIndex;
    public byte[] szGroupName = new byte[32];
}