package com.company.NetSDK;

import java.io.Serializable;

public class CFG_COMMGROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCommNum;
    public CFG_COMM_INFO[] stuComms = new CFG_COMM_INFO[16];

    public CFG_COMMGROUP_INFO() {
        for (int i = 0; i < 16; i++) {
            this.stuComms[i] = new CFG_COMM_INFO();
        }
    }
}