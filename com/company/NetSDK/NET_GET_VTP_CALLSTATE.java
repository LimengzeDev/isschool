package com.company.NetSDK;

import java.io.Serializable;

public class NET_GET_VTP_CALLSTATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCallState;
    public int emCallType;
    public byte[] szCallID = new byte[128];
    public String szTargetID;
}