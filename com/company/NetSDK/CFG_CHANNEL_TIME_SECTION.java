package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_CHANNEL_TIME_SECTION implements Serializable {
    private static final long serialVersionUID = 1;
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 7, 2);

    public CFG_CHANNEL_TIME_SECTION() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 2; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
    }
}