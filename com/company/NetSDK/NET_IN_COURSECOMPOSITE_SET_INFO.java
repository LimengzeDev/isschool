package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_COURSECOMPOSITE_SET_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nClassRoomId;
    public NET_COMPOSITECHANNEL_INFO stuChannelInfo = new NET_COMPOSITECHANNEL_INFO();
}