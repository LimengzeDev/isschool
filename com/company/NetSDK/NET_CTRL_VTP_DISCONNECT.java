package com.company.NetSDK;

import java.io.Serializable;

public class NET_CTRL_VTP_DISCONNECT implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCallType;
    public byte[] szCallID = new byte[128];
    public String szTargetID;
}