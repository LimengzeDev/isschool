package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_ACC_POWEROFF_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nDelayTime;
    public SDK_MSG_HANDLE_EX struHandle = new SDK_MSG_HANDLE_EX();
}