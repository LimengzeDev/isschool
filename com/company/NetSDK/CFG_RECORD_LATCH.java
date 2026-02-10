package com.company.NetSDK;

import java.io.Serializable;

public class CFG_RECORD_LATCH implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nRecordLatchMax;
    public int nRecordLatchMin;
}