package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_FILEBURNED_START implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fBurnFileCallBack cbBurnPos;
    public String szDeviceName;
    public String szFilename;
    public String szMode;
}