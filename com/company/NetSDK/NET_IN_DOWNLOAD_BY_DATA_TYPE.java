package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_DOWNLOAD_BY_DATA_TYPE implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fTimeDownLoadPosCallBack cbDownLoadPos;
    public int emDataType;
    public int emRecordType;
    public CB_fDataCallBack fDownLoadDataCallBack;
    public int nChannelID;
    public NET_TIME stStartTime = new NET_TIME();
    public NET_TIME stStopTime = new NET_TIME();
    public String szSavedFileName;
}