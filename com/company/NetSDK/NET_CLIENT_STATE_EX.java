package com.company.NetSDK;

import java.io.Serializable;

public class NET_CLIENT_STATE_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public int alarminputcount;
    public int channelcount;
    public byte[] alarm = new byte[32];
    public byte[] motiondection = new byte[32];
    public byte[] videolost = new byte[32];
}