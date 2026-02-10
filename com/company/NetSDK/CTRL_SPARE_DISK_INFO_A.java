package com.company.NetSDK;

import java.io.Serializable;

public class CTRL_SPARE_DISK_INFO_A implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCnt;
    public CTRL_SPARE_DISK_INFO[] stSpaceDiskInfo = new CTRL_SPARE_DISK_INFO[32];

    public CTRL_SPARE_DISK_INFO_A() {
        for (int i = 0; i < 32; i++) {
            this.stSpaceDiskInfo[i] = new CTRL_SPARE_DISK_INFO();
        }
    }
}