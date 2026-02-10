package com.company.NetSDK;

import java.io.Serializable;

public class CFG_TRAFFIC_FLOWSTAT_DIR_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emDrivingDir;
    public byte[] szUpGoing = new byte[16];
    public byte[] szDownGoing = new byte[16];
}