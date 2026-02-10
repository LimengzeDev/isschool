package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_NETALARMIN_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nAlarmType;
    public int nChannelID;
    public byte[] szChnName = new byte[64];
    public CFG_ALARM_MSG_HANDLE stuEventHandler = new CFG_ALARM_MSG_HANDLE();
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 7, 6);

    public CFG_NETALARMIN_INFO() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
    }
}