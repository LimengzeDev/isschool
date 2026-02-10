package com.company.NetSDK;

import java.io.Serializable;

public class CFG_PARKING_SPACE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nNumber;
    public int nShieldAreaNum;
    public CFG_REGION stArea = new CFG_REGION();
    public CFG_REGION[] stShieldArea = new CFG_REGION[16];

    public CFG_PARKING_SPACE() {
        for (int i = 0; i < 16; i++) {
            this.stShieldArea[i] = new CFG_REGION();
        }
    }
}