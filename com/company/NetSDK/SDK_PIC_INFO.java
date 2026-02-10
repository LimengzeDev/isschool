package com.company.NetSDK;

import java.io.Serializable;

public class SDK_PIC_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bIsDetected;
    public int dwFileLenth;
    public int dwOffSet;
    public byte[] pszFilePath;
    public SDK_POINT stuPoint = new SDK_POINT();
    public short wHeight;
    public short wWidth;
}