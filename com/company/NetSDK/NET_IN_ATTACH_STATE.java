package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_ATTACH_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fAttachBurnStateCB cbAttachState;
    public long lBurnSession;
    public String szDeviceName;
}