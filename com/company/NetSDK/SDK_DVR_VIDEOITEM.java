package com.company.NetSDK;

import java.io.Serializable;

public class SDK_DVR_VIDEOITEM implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_DVR_VIDEO_WIDGET StOSD_POS = new SDK_DVR_VIDEO_WIDGET();
    public byte[] SzOSD_Name = new byte[64];
}