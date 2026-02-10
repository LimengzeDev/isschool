package com.company.NetSDK;

import java.io.Serializable;

public class NET_NETAPP_TRANSMIT_STAT implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwBytes;
    public int dwCarrier;
    public int dwCollisions;
    public int dwDroped;
    public int dwErrors;
    public int dwOverruns;
    public int dwPackets;
    public int dwSpeed;
    public int dwTxQueue;
}