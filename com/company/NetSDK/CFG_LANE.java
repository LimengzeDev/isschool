package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_LANE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abDetectLine;
    public boolean abPostLine;
    public boolean abPreLine;
    public boolean bDriveDirectionEnable;
    public int emRankType;
    public int nDetectLine;
    public int nDirection;
    public int nDriveDirectionNum;
    public int nLaneId;
    public int nLeftLineNum;
    public int nLeftLineType;
    public int nPostLine;
    public int nPreLine;
    public int nRightLineNum;
    public int nRightLineType;
    public int nStopLineNum;
    public int nTrafficLightNumber;
    public CFG_POLYLINE[] stuLeftLine = new CFG_POLYLINE[20];
    public CFG_POLYLINE[] stuRightLine = new CFG_POLYLINE[20];
    public byte[][] szDriveDirection = (byte[][]) Array.newInstance(byte.class, 8, 128);
    public CFG_POLYLINE[] stuStopLine = new CFG_POLYLINE[20];
    public byte[] byReserved = new byte[1];
    public CFG_POLYLINE[] stuDetectLine = new CFG_POLYLINE[20];
    public CFG_POLYLINE[] stuPreLine = new CFG_POLYLINE[20];
    public CFG_POLYLINE[] stuPostLine = new CFG_POLYLINE[20];
    public CFG_TRAFFIC_FLOWSTAT_DIR_INFO stuTrafficFlowDir = new CFG_TRAFFIC_FLOWSTAT_DIR_INFO();

    public CFG_LANE() {
        for (int i = 0; i < 20; i++) {
            this.stuLeftLine[i] = new CFG_POLYLINE();
        }
        for (int i2 = 0; i2 < 20; i2++) {
            this.stuRightLine[i2] = new CFG_POLYLINE();
        }
        for (int i3 = 0; i3 < 20; i3++) {
            this.stuStopLine[i3] = new CFG_POLYLINE();
        }
        for (int i4 = 0; i4 < 20; i4++) {
            this.stuDetectLine[i4] = new CFG_POLYLINE();
        }
        for (int i5 = 0; i5 < 20; i5++) {
            this.stuPreLine[i5] = new CFG_POLYLINE();
        }
        for (int i6 = 0; i6 < 20; i6++) {
            this.stuPostLine[i6] = new CFG_POLYLINE();
        }
    }
}