package com.company.NetSDK;

import java.io.Serializable;

public class EM_SCADA_DEVICE_STATUS implements Serializable {
    public static final int EM_SCADA_DEVICE_STATUS_ALARM = 1;
    public static final int EM_SCADA_DEVICE_STATUS_KNOWN = -1;
    public static final int EM_SCADA_DEVICE_STATUS_NORMAL = 0;
    public static final int EM_SCADA_DEVICE_STATUS_OFFLINE = 2;
    private static final long serialVersionUID = 1;
}