package com.company.NetSDK;

import java.io.Serializable;

public class CFG_EXALARMBOX_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nAddress;
    public int nPort;
    public byte[] szProtocolName = new byte[32];
    public CFG_COMM_PROP stuCommAttr = new CFG_COMM_PROP();
}