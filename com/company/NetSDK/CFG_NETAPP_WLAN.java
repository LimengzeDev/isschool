package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NETAPP_WLAN implements Serializable {
    private static final long serialVersionUID = 1;
    public int nNum;
    public CFG_WLAN_INFO[] stuWlanInfo = new CFG_WLAN_INFO[8];

    public CFG_NETAPP_WLAN() {
        for (int i = 0; i < 8; i++) {
            this.stuWlanInfo[i] = new CFG_WLAN_INFO();
        }
    }
}