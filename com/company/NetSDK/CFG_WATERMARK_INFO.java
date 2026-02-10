package com.company.NetSDK;

import java.io.Serializable;

public class CFG_WATERMARK_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nChannelID;
    public int nDataType;
    public int nStreamType;
    public byte[] pData = new byte[4096];
}