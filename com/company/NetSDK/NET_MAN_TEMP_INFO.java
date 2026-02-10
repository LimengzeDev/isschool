package com.company.NetSDK;

import java.io.Serializable;

public class NET_MAN_TEMP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bIsOverTemp;
    public boolean bIsUnderTemp;
    public double dbHighTemp;
    public int nLength;
    public int nObjectID;
    public int nOffset;
    public int nTempUnit;
    public NET_RECT stRect = new NET_RECT();
}