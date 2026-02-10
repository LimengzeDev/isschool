package com.company.NetSDK;

import java.io.Serializable;

public class DISKCTRL_SUBAREA implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bIndex;
    public byte bSubareaNum;
    public byte[] bSubareaSize = new byte[32];
}