package com.company.NetSDK;

import java.io.Serializable;

public class CFG_STORAGEFAILURE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public CFG_ALARM_MSG_HANDLE stuEventHandler = new CFG_ALARM_MSG_HANDLE();
}