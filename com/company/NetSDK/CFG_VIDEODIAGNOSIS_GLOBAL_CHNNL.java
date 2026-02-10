package com.company.NetSDK;

import java.io.Serializable;

public class CFG_VIDEODIAGNOSIS_GLOBAL_CHNNL implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abProjectName;
    public boolean abRealProjectName;
    public byte[] szProjectName = new byte[260];
    public byte[] szRealProjectName = new byte[260];
}