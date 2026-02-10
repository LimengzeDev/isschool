package com.company.NetSDK;

import java.io.Serializable;

public class NET_CFG_SCADA_CONTROLLER_SITE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nControllerNum;
    public NET_SCADA_CONTROLLER_SITE_INFO[] stuControllerInfo = new NET_SCADA_CONTROLLER_SITE_INFO[128];

    public NET_CFG_SCADA_CONTROLLER_SITE_INFO() {
        for (int i = 0; i < 128; i++) {
            this.stuControllerInfo[i] = new NET_SCADA_CONTROLLER_SITE_INFO();
        }
    }
}