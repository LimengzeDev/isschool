package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_VERSION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byDevType;
    public int dwGeographySoftwareBuildDate;
    public int dwHardwareDate;
    public int dwPeripheralSoftwareBuildDate;
    public int dwSoftwareBuildDate;
    public int dwWebBuildDate;
    public int nProtocalVer;
    public byte[] szDevSerialNo = new byte[48];
    public byte[] szDevType = new byte[32];
    public byte[] szSoftWareVersion = new byte[128];
    public byte[] szPeripheralSoftwareVersion = new byte[128];
    public byte[] szGeographySoftwareVersion = new byte[128];
    public byte[] szHardwareVersion = new byte[128];
    public byte[] szWebVersion = new byte[128];
}