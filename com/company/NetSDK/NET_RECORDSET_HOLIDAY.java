package com.company.NetSDK;

import java.io.Serializable;

public class NET_RECORDSET_HOLIDAY implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nDoorNum;
    public int nRecNo;
    public int[] sznDoors = new int[32];
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
    public byte[] szHolidayNo = new byte[32];
}