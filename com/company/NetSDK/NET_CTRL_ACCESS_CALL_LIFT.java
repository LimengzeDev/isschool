package com.company.NetSDK;

import java.io.Serializable;

public class NET_CTRL_ACCESS_CALL_LIFT implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCallLiftAction;
    public int emCallLiftCmd;
    public int nChannelID;
    public byte[] szSrcFloor = new byte[16];
    public byte[] szDestFloor = new byte[16];
}