package com.company.NetSDK;

import java.io.Serializable;

public class SDK_OUT_MONITORWALL_GET_SCENE implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_MONITORWALL_SCENE stuScene;
    public byte[] szName = new byte[128];
}