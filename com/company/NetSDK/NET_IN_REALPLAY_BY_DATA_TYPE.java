package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_REALPLAY_BY_DATA_TYPE implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fRealDataCallBackEx cbRealData;
    public int emDataType;
    public int nChannelID;
    public int rType;
    public String szSavedFileName;
}