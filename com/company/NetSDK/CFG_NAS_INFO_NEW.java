package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NAS_INFO_NEW implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nCharEncoding;
    public int nPort;
    public int nPortocol;
    public int nStreamID;
    public int nTimeOut;
    public byte[] szName = new byte[128];
    public byte[] szAddress = new byte[256];
    public byte[] szUser = new byte[64];
    public byte[] szPassword = new byte[128];
    public byte[] szDirectory = new byte[128];
    public CFG_NET_TIME_EX stuUpdateTime = new CFG_NET_TIME_EX();
}