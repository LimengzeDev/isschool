package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_ATTACH_VK implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bContainPrevVKInfo;
    public NET_VKINFO stuCurrentVKInfo = new NET_VKINFO();
    public NET_VKINFO stuPrevVKInfo = new NET_VKINFO();
}