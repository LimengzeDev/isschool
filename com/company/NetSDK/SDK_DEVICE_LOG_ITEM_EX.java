package com.company.NetSDK;

import java.io.Serializable;

public class SDK_DEVICE_LOG_ITEM_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bUnionType;
    public int nLogType;
    public byte[] szOperator = new byte[16];
    public byte[] szLogContext = new byte[64];
    public byte[] szOperation = new byte[32];
    public byte[] szDetailContext = new byte[4096];
    public SDKDEVTIME stuOperateTime = new SDKDEVTIME();
    public SDK_LOG_ITEM_OLD stuOldLog = new SDK_LOG_ITEM_OLD();
}