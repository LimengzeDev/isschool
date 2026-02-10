package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_COURSERECORD_SETINFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int[] nCanRecord = new int[64];
    public int nChannelNum;
    public int nClassRoomID;
}