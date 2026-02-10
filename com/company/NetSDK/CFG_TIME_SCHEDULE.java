package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_TIME_SCHEDULE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnableHoliday;
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 8, 6);

    public CFG_TIME_SCHEDULE() {
        for (int i = 0; i < 8; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
    }
}