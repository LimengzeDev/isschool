package com.company.NetSDK;

import java.io.Serializable;

public class NET_VTP_CALL_STATE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCallState;
    public byte[] szNumber = new byte[128];
    public byte[] szCallID = new byte[128];
}