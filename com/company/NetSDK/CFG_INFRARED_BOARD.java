package com.company.NetSDK;

import java.io.Serializable;

public class CFG_INFRARED_BOARD implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCategory;
    public int nCommPort;
    public int nID;
    public int nTemplateID;
    public byte[] szName = new byte[64];
}