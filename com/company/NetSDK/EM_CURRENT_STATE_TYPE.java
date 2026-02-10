package com.company.NetSDK;

import java.io.Serializable;

public class EM_CURRENT_STATE_TYPE implements Serializable {
    public static final int EM_CURRENT_STATE_NORMAL = 2;
    public static final int EM_CURRENT_STATE_OVER_CURRENT = 1;
    public static final int EM_CURRENT_STATE_UNDER_CURRENT = 3;
    public static final int EM_CURRENT_STATE_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}