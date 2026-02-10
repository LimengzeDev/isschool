package com.company.NetSDK;

import java.io.Serializable;

public class NET_RECORD_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCompression;
    public int nFileLen;
    public int nFileLenEx;
    public int nFileType;
    public int nRealChannel;
    public int nTime;
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
}