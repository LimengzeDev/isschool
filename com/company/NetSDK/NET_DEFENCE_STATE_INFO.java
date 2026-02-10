package com.company.NetSDK;

import java.io.Serializable;

public class NET_DEFENCE_STATE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_IN_DEFENCE_STATE_INFO stuIn = new NET_IN_DEFENCE_STATE_INFO();
    public NET_OUT_DEFENCE_STATE_INFO stuOut = new NET_OUT_DEFENCE_STATE_INFO();
}