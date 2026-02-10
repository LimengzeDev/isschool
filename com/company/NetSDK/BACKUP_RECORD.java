package com.company.NetSDK;

import java.io.Serializable;

public class BACKUP_RECORD implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRecordNum;
    public byte[] szDeviceName = new byte[32];
    public NET_RECORDFILE_INFO[] stuRecordInfo = new NET_RECORDFILE_INFO[1024];

    public BACKUP_RECORD() {
        for (int i = 0; i < 1024; i++) {
            this.stuRecordInfo[i] = new NET_RECORDFILE_INFO();
        }
    }
}