package com.company.NetSDK;

import java.io.Serializable;

public class CTRL_ARM_DISARM_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bState;
    public int emSceneMode;
    public String szDevID;
    public String szDevPwd;
}