package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_RECORD_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abHolidaySchedule;
    public boolean bHolidayEn;
    public boolean bRedundancyEn;
    public int nChannelID;
    public int nPreRecTime;
    public int nProtocolVer;
    public int nStreamType;
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 7, 6);
    public CFG_TIME_SECTION[] stuHolTimeSection = new CFG_TIME_SECTION[6];

    public CFG_RECORD_INFO() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
        for (int i3 = 0; i3 < 6; i3++) {
            this.stuHolTimeSection[i3] = new CFG_TIME_SECTION();
        }
    }
}