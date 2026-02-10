package com.company.NetSDK;

import java.io.Serializable;

public class CFG_TRAFFIC_SNAP_MODE implements Serializable {
    public static final int TRAFFIC_SNAP_MODE_AUTO = 0;
    public static final int TRAFFIC_SNAP_MODE_COIL = 1;
    public static final int TRAFFIC_SNAP_MODE_COIL_PICANALYSIS = 2;
    public static final int TRAFFIC_SNAP_MODE_MIX_IDENTIFY = 5;
    public static final int TRAFFIC_SNAP_MODE_STREAM = 3;
    public static final int TRAFFIC_SNAP_MODE_STREAM_IDENTIFY = 4;
    private static final long serialVersionUID = 1;
}