package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DROPBOXTOKEN_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bKeyValid;
    public byte[] szDropBoxToken = new byte[128];
}