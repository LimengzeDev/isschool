package com.company.NetSDK;

import java.io.Serializable;

public class NET_EXALARMCHANNELS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelNum;
    public int nExAlarmBoxNum;
    public byte[] szChannelName = new byte[128];
}