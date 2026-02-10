package com.company.NetSDK;

import java.io.Serializable;

public class NET_VIDEOIN_CONFLICT_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bConflict;
    public int nConflictNum;
    public NET_CONFLICT_TYPE[] stuConflict = new NET_CONFLICT_TYPE[128];

    public NET_VIDEOIN_CONFLICT_CAPS() {
        for (int i = 0; i < 128; i++) {
            this.stuConflict[i] = new NET_CONFLICT_TYPE();
        }
    }
}