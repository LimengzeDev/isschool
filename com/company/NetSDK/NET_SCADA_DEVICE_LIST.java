package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_DEVICE_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMax;
    public int nRet;
    public NET_SCADA_DEVICE_ID_INFO[] pstuDeviceIDInfo;

    public NET_SCADA_DEVICE_LIST() {
        this.nMax = 1;
        this.pstuDeviceIDInfo = r0;
        NET_SCADA_DEVICE_ID_INFO[] net_scada_device_id_infoArr = {new NET_SCADA_DEVICE_ID_INFO()};
    }

    public NET_SCADA_DEVICE_LIST(int i) {
        this.nMax = i;
        if (i > 0) {
            this.pstuDeviceIDInfo = new NET_SCADA_DEVICE_ID_INFO[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.pstuDeviceIDInfo[i2] = new NET_SCADA_DEVICE_ID_INFO();
            }
        }
    }
}