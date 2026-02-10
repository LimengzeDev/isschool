package com.hikvision.netsdk;

public class NET_DVR_PLAN_CFG extends NET_DVR_CONFIG {
    public byte byPlanNo;
    public byte byValid;
    public byte byWallNo;
    public byte byWorkMode;
    public int dwPlanNo;
    public int dwWorkCount;
    public byte[] byPlanName = new byte[32];
    public NET_DVR_TIME_EX struTime = new NET_DVR_TIME_EX();
    public NET_DVR_CYCLE_TIME[] struTimeCycle = new NET_DVR_CYCLE_TIME[7];
    public NET_DVR_PLAN_INFO[] strPlanEntry = new NET_DVR_PLAN_INFO[32];

    public NET_DVR_PLAN_CFG() {
        for (int i = 0; i < 7; i++) {
            this.struTimeCycle[i] = new NET_DVR_CYCLE_TIME();
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.strPlanEntry[i2] = new NET_DVR_PLAN_INFO();
        }
    }
}