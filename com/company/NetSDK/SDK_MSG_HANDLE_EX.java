package com.company.NetSDK;

import java.io.Serializable;

public class SDK_MSG_HANDLE_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bLog;
    public byte bMMSEn;
    public byte bMatrixEn;
    public byte bMessageToNet;
    public byte bSnapshotPeriod;
    public byte byEmailMaxLength;
    public byte byEmailMaxTime;
    public byte byEmailType;
    public byte bySnapshotTimes;
    public int dwActionFlag;
    public int dwActionMask;
    public int dwDuration;
    public int dwEventLatch;
    public int dwMatrix;
    public int dwRecLatch;
    public byte[] byRelAlarmOut = new byte[32];
    public byte[] byRecordChannel = new byte[32];
    public byte[] bySnap = new byte[32];
    public byte[] byTour = new byte[32];
    public SDK_PTZ_LINK[] struPtzLink = new SDK_PTZ_LINK[32];
    public byte[] byRelWIAlarmOut = new byte[32];
    public byte[] byTour2 = new byte[32];

    public SDK_MSG_HANDLE_EX() {
        for (int i = 0; i < 32; i++) {
            this.struPtzLink[i] = new SDK_PTZ_LINK();
        }
    }
}