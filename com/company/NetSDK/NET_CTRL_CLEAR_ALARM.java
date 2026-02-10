package com.company.NetSDK;

import java.io.Serializable;

public class NET_CTRL_CLEAR_ALARM implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEventType;
    public int emAlarmType;
    public int nChannelID;
    public int nEventType;
    public String szDevPwd;
}