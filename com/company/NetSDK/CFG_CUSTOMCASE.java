package com.company.NetSDK;

import java.io.Serializable;

public class CFG_CUSTOMCASE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bCaseNoOsdEn;
    public byte[] szCaseTitle = new byte[128];
    public byte[] szCaseContent = new byte[256];
}