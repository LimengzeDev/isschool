package com.company.NetSDK;

import java.io.Serializable;

public class MANUAL_SNAP_PARAMETER implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] bySequence = new byte[64];
    public int nChannel;
}