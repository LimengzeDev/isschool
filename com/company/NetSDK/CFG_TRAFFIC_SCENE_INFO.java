package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_TRAFFIC_SCENE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abCompatibleMode;
    public boolean bHangingWordPlate;
    public boolean bNonStdPolicePlate;
    public boolean bYellowPlateLetter;
    public float fCameraDistance;
    public float fCameraHeight;
    public int nCompatibleMode;
    public int nFarDistance;
    public int nJudgment;
    public int nLaneNum;
    public int nLeftDivisionPtCount;
    public int nLightGroupNum;
    public int nNearDistance;
    public int nParkingSpaceNum;
    public int nPlateHintNum;
    public int nPlateMatch;
    public int nReportMode;
    public int nRightDivisionPtCount;
    public byte[] szSubType = new byte[128];
    public CFG_POLYGON stuNearDetectPoint = new CFG_POLYGON();
    public CFG_POLYGON stuFarDectectPoint = new CFG_POLYGON();
    public byte[][] szPlateHints = (byte[][]) Array.newInstance(byte.class, 8, 128);
    public CFG_LANE[] stuLanes = new CFG_LANE[8];
    public CFG_LIGHTGROUPS[] stLightGroups = new CFG_LIGHTGROUPS[8];
    public CFG_POLYLINE[] stLeftDivisionLine = new CFG_POLYLINE[20];
    public CFG_POLYLINE[] stRightDivisionLine = new CFG_POLYLINE[20];
    public CFG_ADJUST_LIGHT_COLOR stAdjustLightColor = new CFG_ADJUST_LIGHT_COLOR();
    public CFG_PARKING_SPACE[] stParkingSpaces = new CFG_PARKING_SPACE[6];

    public CFG_TRAFFIC_SCENE_INFO() {
        for (int i = 0; i < 8; i++) {
            this.stuLanes[i] = new CFG_LANE();
        }
        for (int i2 = 0; i2 < 8; i2++) {
            this.stLightGroups[i2] = new CFG_LIGHTGROUPS();
        }
        for (int i3 = 0; i3 < 20; i3++) {
            this.stLeftDivisionLine[i3] = new CFG_POLYLINE();
        }
        for (int i4 = 0; i4 < 20; i4++) {
            this.stRightDivisionLine[i4] = new CFG_POLYLINE();
        }
        for (int i5 = 0; i5 < 6; i5++) {
            this.stParkingSpaces[i5] = new CFG_PARKING_SPACE();
        }
    }
}