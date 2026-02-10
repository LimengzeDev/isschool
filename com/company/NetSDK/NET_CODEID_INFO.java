package com.company.NetSDK;

import java.io.Serializable;

public class NET_CODEID_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int emMode;
    public int emSenseMethod;
    public int emType;
    public int nChannel;
    public int nMaxCards;
    public int nMaxFingerprints;
    public int nMaxPwd;
    public int nTaskID;
    public long nWirelessId;
    public byte[] szName = new byte[8];
    public byte[] szCustomName = new byte[64];
    public byte[] szSerialNumber = new byte[32];
    public byte[] szRoomNo = new byte[64];
}