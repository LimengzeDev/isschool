package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_IPIFILTER_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public IPIFILTER_INFO BannedIP = new IPIFILTER_INFO();
    public IPIFILTER_INFO TrustIP = new IPIFILTER_INFO();
    public int dwEnable;
    public int dwType;
}