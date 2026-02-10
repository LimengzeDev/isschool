package com.company.NetSDK;

import java.io.Serializable;

public class EM_SIMSTATE_MODE implements Serializable {
    public static final int EM_SIMSTATE_EXIST = 2;
    public static final int EM_SIMSTATE_PINLOCK = 4;
    public static final int EM_SIMSTATE_PUKLOCK = 5;
    public static final int EM_SIMSTATE_UNEXIST = 1;
    public static final int EM_SIMSTATE_UNKNOWN = 0;
    public static final int EM_SIMSTATE_UNMATCH = 3;
    private static final long serialVersionUID = 1;
}