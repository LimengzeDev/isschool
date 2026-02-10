package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DEVRECORDGROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelNum;
    public CFG_DEVRECORD_INFO[] stuDevRecordInfo = new CFG_DEVRECORD_INFO[256];

    public CFG_DEVRECORDGROUP_INFO() {
        for (int i = 0; i < 256; i++) {
            this.stuDevRecordInfo[i] = new CFG_DEVRECORD_INFO();
        }
    }
}