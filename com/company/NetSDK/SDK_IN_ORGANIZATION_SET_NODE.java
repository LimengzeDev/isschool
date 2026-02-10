package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_ORGANIZATION_SET_NODE implements Serializable {
    private static final long serialVersionUID = 1;
    public String pszPath;
    public SDK_ORGANIZATION_NODE stuNode = new SDK_ORGANIZATION_NODE();
}