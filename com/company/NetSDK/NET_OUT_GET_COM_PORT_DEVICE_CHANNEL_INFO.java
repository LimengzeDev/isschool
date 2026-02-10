package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_COM_PORT_DEVICE_CHANNEL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nDeviceCount;
    public int nMaxOnlineDeviceCount;
    public int nRetOnlineDeviceCount;
    public int[] pOnlineChannel;

    public NET_OUT_GET_COM_PORT_DEVICE_CHANNEL_INFO(int i) {
        this.nMaxOnlineDeviceCount = i;
        this.pOnlineChannel = new int[i];
    }
}