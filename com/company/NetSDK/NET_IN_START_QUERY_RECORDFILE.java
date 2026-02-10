package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_START_QUERY_RECORDFILE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bByTime;
    public CB_fQueryRecordFileCallBack cbFunc;
    public long dwUser;
    public int nChannelId;
    public int nRecordFileType;
    public int nStreamType;
    public int nWaitTime;
    public String pchCardid;
    public NET_TIME stEndTime;
    public NET_TIME stStartTime;
}