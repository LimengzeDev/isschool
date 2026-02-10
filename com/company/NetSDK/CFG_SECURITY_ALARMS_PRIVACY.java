package com.company.NetSDK;

import java.io.Serializable;

public class CFG_SECURITY_ALARMS_PRIVACY implements Serializable {
    private static final long serialVersionUID = -1080096967868079750L;
    public boolean bEnable;
    public byte[] szCode = new byte[64];
}