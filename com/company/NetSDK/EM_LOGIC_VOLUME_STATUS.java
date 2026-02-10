package com.company.NetSDK;

import java.io.Serializable;

public class EM_LOGIC_VOLUME_STATUS implements Serializable {
    public static final int EM_LOGIC_VOLUME_STATUS_LV_NEED_REPAIR = 1;
    public static final int EM_LOGIC_VOLUME_STATUS_LV_REPAIRING = 2;
    public static final int EM_LOGIC_VOLUME_STATUS_LV_REPAIR_COMPLETE = 3;
    public static final int EM_LOGIC_VOLUME_STATUS_NOT_NEED_REPAIR = 0;
    public static final int EM_LOGIC_VOLUME_STATUS_UNKNOWN = -1;
    private static final long serialVersionUID = 1;
}