package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ACCESS_CTL_EVENT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bStatus;
    public int emAttendanceState;
    public int emCardType;
    public int emEventType;
    public int emOpenMethod;
    public int emStatus;
    public int nDoor;
    public int nErrorCode;
    public int nNumbers;
    public int nPunchingRecNo;
    public byte[] szDoorName = new byte[128];
    public NET_TIME stuTime = new NET_TIME();
    public byte[] szCardNo = new byte[32];
    public byte[] szPwd = new byte[64];
    public byte[] szReaderID = new byte[32];
    public byte[] szUserID = new byte[64];
    public byte[] szSnapURL = new byte[256];
    public byte[] szSN = new byte[32];
    public byte[] szQRCode = new byte[512];
    public byte[] szCallLiftFloor = new byte[16];
}