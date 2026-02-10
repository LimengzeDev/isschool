package com.company.NetSDK;

import java.io.Serializable;

public class NET_HDD_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public double dbTotalSize;
    public int nPartitionNum;
    public int nState;
    public NET_PARTITION_STATE[] stuPartitions = new NET_PARTITION_STATE[32];

    public NET_HDD_STATE() {
        for (int i = 0; i < 32; i++) {
            this.stuPartitions[i] = new NET_PARTITION_STATE();
        }
    }
}