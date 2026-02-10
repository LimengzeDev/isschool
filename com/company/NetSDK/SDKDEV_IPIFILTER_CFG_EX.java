package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_IPIFILTER_CFG_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public IPIFILTER_INFO_EX BannedIP = new IPIFILTER_INFO_EX();
    public IPIFILTER_INFO_EX TrustIP = new IPIFILTER_INFO_EX();
    public int dwEnable;
    public int dwType;
}