package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_StorageGroupChannel implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxPictures;
    public byte[] szPath = new byte[32];
}