package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_GET_CAMERA_STATEINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bGetAllFlag;
    public int[] nChannels = new int[1024];
    public int nValidNum;
}