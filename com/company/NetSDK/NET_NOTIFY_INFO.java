package com.company.NetSDK;

import java.io.Serializable;

public class NET_NOTIFY_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAlarmEvents;
    public boolean bOperationEvents;
    public boolean bSystemEvents;
    public int emType;
}