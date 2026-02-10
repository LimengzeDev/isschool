package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_VIDEO_FRAME_LOSS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelID;
    public int nEventAction;
    public int nPort;
    public byte[] szIP = new byte[40];
}