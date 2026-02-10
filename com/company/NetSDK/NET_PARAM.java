package com.company.NetSDK;

import java.io.Serializable;

public class NET_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bDetectDisconnTime;
    public byte bKeepLifeInterval;
    public byte byNetType;
    public byte byPlaybackBufSize;
    public int nConnectBufSize;
    public int nConnectTime;
    public int nConnectTryNum;
    public int nGetConnInfoTime;
    public int nGetDevInfoTime;
    public int nPicBufSize;
    public int nSearchRecordTime;
    public int nSubConnectSpaceTime;
    public int nWaittime;
    public int nsubDisconnetTime;
}