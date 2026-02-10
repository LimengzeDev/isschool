package com.company.NetSDK;

import java.io.Serializable;

public class NET_ACCESSCTLCARD_STATE implements Serializable {
    public static final int NET_ACCESSCTLCARD_STATE_ARREARAGE = 8;
    public static final int NET_ACCESSCTLCARD_STATE_FREEZE = 4;
    public static final int NET_ACCESSCTLCARD_STATE_LOGOFF = 2;
    public static final int NET_ACCESSCTLCARD_STATE_LOSE = 1;
    public static final int NET_ACCESSCTLCARD_STATE_NORMAL = 0;
    public static final int NET_ACCESSCTLCARD_STATE_OVERDUE = 16;
    public static final int NET_ACCESSCTLCARD_STATE_PREARREARAGE = 32;
    public static final int NET_ACCESSCTLCARD_STATE_UNKNOWN = -1;
    private static final long serialVersionUID = 1;
}