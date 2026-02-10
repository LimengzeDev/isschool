package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_VKINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bContainPrevVKInfo;
    public NET_VKINFO stuVKInfo = new NET_VKINFO();
    public NET_VKINFO stuPrevVKInfo = new NET_VKINFO();
}