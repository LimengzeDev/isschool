package com.company.NetSDK;

import java.io.Serializable;

public class NET_CB_CANDATA implements Serializable {
    private static final long serialVersionUID = 1;
    public int nDataLength;
    public char[] pDataContent;
}