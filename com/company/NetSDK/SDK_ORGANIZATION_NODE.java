package com.company.NetSDK;

import java.io.Serializable;

public class SDK_ORGANIZATION_NODE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nNodeType;
    public SDK_ORGANIZATION_NODE_LOGIC_OBJECT stuLogicObject = new SDK_ORGANIZATION_NODE_LOGIC_OBJECT();
    public SDK_ORGANIZATION_NODE_DIRECTORY stuDirectory = new SDK_ORGANIZATION_NODE_DIRECTORY();
}