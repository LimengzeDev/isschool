package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_MARK_FILE_BY_TIME implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bFlag;
    public int nChannel;
    public NET_TIME_EX stuStartTime = new NET_TIME_EX();
    public NET_TIME_EX stuEndTime = new NET_TIME_EX();
}