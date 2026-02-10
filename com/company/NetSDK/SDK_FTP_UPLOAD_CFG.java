package com.company.NetSDK;

import java.io.Serializable;

public class SDK_FTP_UPLOAD_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_FTP_UPLOAD_CFG_INNER[] struPeriod = new SDK_FTP_UPLOAD_CFG_INNER[2];

    public SDK_FTP_UPLOAD_CFG() {
        for (int i = 0; i < 2; i++) {
            this.struPeriod[i] = new SDK_FTP_UPLOAD_CFG_INNER();
        }
    }
}