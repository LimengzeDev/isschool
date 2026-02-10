package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_RAID_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRaidNumber;
    public RAID_STATE_INFO[] stuRaidInfo = new RAID_STATE_INFO[16];

    public ALARM_RAID_INFO() {
        for (int i = 0; i < 16; i++) {
            this.stuRaidInfo[i] = new RAID_STATE_INFO();
        }
    }
}