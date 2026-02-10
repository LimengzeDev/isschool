package com.company.NetSDK;

import java.io.Serializable;

public class CTRL_ARM_DISARM_PARAM_EX_IN implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSceneMode;
    public int emState;
    public String szDevID;
    public String szDevPwd;
}