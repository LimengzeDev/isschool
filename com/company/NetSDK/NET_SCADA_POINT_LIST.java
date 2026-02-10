package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_POINT_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nIndexValidNum;
    public int[] nIndex = new int[8];
    public byte[] szPath = new byte[256];
}