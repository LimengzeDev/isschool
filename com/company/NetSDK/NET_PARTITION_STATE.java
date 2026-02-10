package com.company.NetSDK;

import java.io.Serializable;

public class NET_PARTITION_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public double dbRemainSize;
    public double dbTotalSize;
    public int nStatus;
}