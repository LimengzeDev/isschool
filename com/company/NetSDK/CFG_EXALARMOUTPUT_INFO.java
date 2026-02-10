package com.company.NetSDK;

import java.io.Serializable;

public class CFG_EXALARMOUTPUT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nOutputMode;
    public byte[] szChnName = new byte[64];
}