package com.company.NetSDK;

import java.io.Serializable;

public class CTRL_SPARE_DISK_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nIndex;
    public byte[] szAction = new byte[16];
    public byte[] szScope = new byte[16];
    public byte[] szName = new byte[16];
}