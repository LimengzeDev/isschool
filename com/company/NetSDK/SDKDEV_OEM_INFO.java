package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_OEM_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szVendor = new byte[128];
    public byte[] szType = new byte[128];
}