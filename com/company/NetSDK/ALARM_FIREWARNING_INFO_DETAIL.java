package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_FIREWARNING_INFO_DETAIL implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nWarningInfoCount;
    public NET_FIREWARNING_INFO[] stuFireWarningInfo = new NET_FIREWARNING_INFO[4];

    public ALARM_FIREWARNING_INFO_DETAIL() {
        for (int i = 0; i < 4; i++) {
            this.stuFireWarningInfo[i] = new NET_FIREWARNING_INFO();
        }
    }
}