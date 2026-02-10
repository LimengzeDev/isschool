package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_IVS_SHOOTINGSCORERECOGNITION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bRuleEnable;
    public int nCaliber;
    public int nObjectTypeNum;
    public int nPtzPresetId;
    public int nRound;
    public int nSensitivity;
    public byte[] szRuleName = new byte[128];
    public byte[][] szObjectTypes = (byte[][]) Array.newInstance(byte.class, 16, 128);
    public CFG_ALARM_MSG_HANDLE stuEventHandler = new CFG_ALARM_MSG_HANDLE();
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 7, 10);
    public CFG_REGION stuDetectRegion = new CFG_REGION();

    public CFG_IVS_SHOOTINGSCORERECOGNITION_INFO() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 10; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
    }
}