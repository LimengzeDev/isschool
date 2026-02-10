package com.company.NetSDK;

import java.io.Serializable;

public class NET_RECORD_ACCESSQRCODE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nLeftTimes;
    public int nRecNo;
    public byte[] szQRCode = new byte[128];
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
}