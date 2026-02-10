package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class AV_CFG_MonitorWallBlock implements Serializable {
    private static final long serialVersionUID = 1;
    public int nColumn;
    public int nLine;
    public int nTVCount;
    public AV_CFG_Rect stuRect = new AV_CFG_Rect();
    public AV_CFG_MonitorWallTVOut[] stuTVs = new AV_CFG_MonitorWallTVOut[128];
    public CFG_TIME_SECTION[][] stuTimeSection = (CFG_TIME_SECTION[][]) Array.newInstance(CFG_TIME_SECTION.class, 7, 6);
    public byte[] szName = new byte[64];
    public byte[] szCompositeID = new byte[64];

    public AV_CFG_MonitorWallBlock() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 6; i2++) {
                this.stuTimeSection[i][i2] = new CFG_TIME_SECTION();
            }
        }
        for (int i3 = 0; i3 < 128; i3++) {
            this.stuTVs[i3] = new AV_CFG_MonitorWallTVOut();
        }
    }
}