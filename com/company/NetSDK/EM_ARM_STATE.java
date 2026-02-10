package com.company.NetSDK;

import java.io.Serializable;

public class EM_ARM_STATE implements Serializable {
    public static final int EM_ARM_STATE_DISARMING = 6;
    public static final int EM_ARM_STATE_FORCEARMING = 5;
    public static final int EM_ARM_STATE_PARTIAL1_ARMING = 2;
    public static final int EM_ARM_STATE_PARTIAL1_PARTIAL2_ARMING = 4;
    public static final int EM_ARM_STATE_PARTIAL2_ARMING = 3;
    public static final int EM_ARM_STATE_TOTAL_ARMING = 1;
    public static final int EM_ARM_STATE_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}