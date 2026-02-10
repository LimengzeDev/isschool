package com.company.NetSDK;

import java.io.Serializable;

public class NET_EVENT_INFO_TO_CONFIRM implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwEventType;
    public int lTime;
    public NET_TIME stuTime = new NET_TIME();
}