package com.company.NetSDK;

import java.io.Serializable;

public class CTRL_ARM_DISARM_PARAM_EX_OUT implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwLinkNum;
    public int dwSourceNum;
    public int[] nSource = new int[256];
    public int[] nLink = new int[256];
}