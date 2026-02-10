package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_MACHINE_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szMachineName = new byte[64];
    public byte[] szMachineAddress = new byte[64];
}