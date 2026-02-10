package com.hikvision.netsdk;

public class NET_ITS_PLATE_RESULT extends NET_DVR_BASE_ALARM {
    public byte byAlarmDataType;
    public byte byBarrierGateCtrlType;
    public byte byCarDirectionType;
    public byte byChanIndex;
    public byte byCopilotSafebelt;
    public byte byCopilotSunVisor;
    public byte byDetSceneID;
    public byte byDetectType;
    public byte byDir;
    public byte byDriveChan;
    public byte byFeaturePicNo;
    public byte byGroupNum;
    public byte byIllegalFromatType;
    public byte byPicNo;
    public byte byPilotCall;
    public byte byPilotSafebelt;
    public byte byPilotSunVisor;
    public byte byPostPicNo;
    public byte byRelaLaneDirectionType;
    public byte bySecondCam;
    public byte byVehicleAttribute;
    public byte byVehicleType;
    public int dwCustomIllegalType;
    public int dwIllegalTime;
    public int dwMatchNo;
    public int dwPicNum;
    public int pIllegalInfoBuf;
    public int wIllegalType;
    public int wSpeedLimit;
    public byte[] byIllegalSubType = new byte[8];
    public byte[] byRes2 = new byte[2];
    public NET_DVR_PLATE_INFO struPlateInfo = new NET_DVR_PLATE_INFO();
    public NET_DVR_VEHICLE_INFO struVehicleInfo = new NET_DVR_VEHICLE_INFO();
    public byte[] byMonitoringSiteID = new byte[48];
    public byte[] byDeviceID = new byte[48];
    public byte[] byRes4 = new byte[4];
    public NET_DVR_TIME_V30 struSnapFirstPicTime = new NET_DVR_TIME_V30();
    public NET_ITS_PICTURE_INFO[] struPicInfo = new NET_ITS_PICTURE_INFO[6];

    public NET_ITS_PLATE_RESULT() {
        for (int i = 0; i < 6; i++) {
            this.struPicInfo[i] = new NET_ITS_PICTURE_INFO();
        }
    }
}