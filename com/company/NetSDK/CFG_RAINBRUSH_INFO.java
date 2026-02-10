package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_RAINBRUSH_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public boolean bProtectEnable;
    public byte bSpeedRate;
    public int nInterval;
    public int nProtectTime;
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 7, 6);

    public CFG_RAINBRUSH_INFO() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
    }
}