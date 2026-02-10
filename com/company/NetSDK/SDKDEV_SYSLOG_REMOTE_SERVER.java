package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_SYSLOG_REMOTE_SERVER implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bEnable;
    public int nServerPort;
    public byte[] szServerIp = new byte[64];
}