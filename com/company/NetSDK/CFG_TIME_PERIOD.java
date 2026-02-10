package com.company.NetSDK;

import java.io.Serializable;

public class CFG_TIME_PERIOD implements Serializable {
    private static final long serialVersionUID = 1;
    public CFG_TIME stuStartTime = new CFG_TIME();
    public CFG_TIME stuEndTime = new CFG_TIME();
}