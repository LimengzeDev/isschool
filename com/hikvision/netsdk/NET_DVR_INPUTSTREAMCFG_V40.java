package com.hikvision.netsdk;

public class NET_DVR_INPUTSTREAMCFG_V40 {
    public byte byCamMode;
    public byte byColorMode;
    public byte byJointMatrix;
    public byte byJointNo;
    public byte byScreenServer;
    public byte byStatus;
    public byte byValid;
    public byte byVideoFormat;
    public int dwInputSignalNo;
    public int dwResolution;
    public short wBoardNum;
    public short wInputIdxOnBoard;
    public short wInputNo;
    public byte[] sCamName = new byte[32];
    public NET_DVR_VIDEOEFFECT struVideoEffect = new NET_DVR_VIDEOEFFECT();
    public NET_DVR_PU_STREAM_CFG struPuStream = new NET_DVR_PU_STREAM_CFG();
    public byte[] sGroupName = new byte[32];
    public byte[] byRes1 = new byte[2];
    public byte[] byRes = new byte[120];
}