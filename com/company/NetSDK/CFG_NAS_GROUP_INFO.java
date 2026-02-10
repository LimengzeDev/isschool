package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NAS_GROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nNasNum;
    public CFG_NAS_INFO_NEW[] stuNasInfo = new CFG_NAS_INFO_NEW[16];

    public CFG_NAS_GROUP_INFO() {
        for (int i = 0; i < 16; i++) {
            this.stuNasInfo[i] = new CFG_NAS_INFO_NEW();
        }
    }
}