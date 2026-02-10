package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_MONITORWALL_GET_COLL_SCHD implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCollectionNum;
    public MONITORWALL_COLLECTION_SCHEDULE[] stuCollShedule = new MONITORWALL_COLLECTION_SCHEDULE[64];

    public NET_OUT_MONITORWALL_GET_COLL_SCHD() {
        for (int i = 0; i < 64; i++) {
            this.stuCollShedule[i] = new MONITORWALL_COLLECTION_SCHEDULE();
        }
    }
}