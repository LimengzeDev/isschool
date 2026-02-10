package com.company.NetSDK;

import java.io.Serializable;

public class CFG_COMM_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAddress;
    public char[] szProtocolName = new char[32];
    public CFG_COMM_PROP stuAttribute = new CFG_COMM_PROP();
}