package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_GPS_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nChannel;
    public NET_SET_GPS_STATUS_INFO stGPSInfo = new NET_SET_GPS_STATUS_INFO();
}