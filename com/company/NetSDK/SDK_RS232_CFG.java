package com.company.NetSDK;

import java.io.Serializable;

public class SDK_RS232_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byFunction;
    public SDK_COMM_PROP struComm = new SDK_COMM_PROP();
}