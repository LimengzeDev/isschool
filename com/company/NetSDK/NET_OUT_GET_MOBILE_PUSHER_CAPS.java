package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_MOBILE_PUSHER_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAddNotification;
    public boolean bDelNotification;
    public boolean bEnablePush;
    public boolean bPushEventSchedule;
    public boolean bSupportPriority;
}