package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_SERVER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bServerIpExEn;
    public int nServerPort;
    public byte[] szServerIp = new byte[32];
    public byte[] szServerIpEx = new byte[60];
}