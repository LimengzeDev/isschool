package com.company.NetSDK;

import java.io.Serializable;

public class SDK_STORAGE_DEVICE_NAME implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szName = new byte[128];
}