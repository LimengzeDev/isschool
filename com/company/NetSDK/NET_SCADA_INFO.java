package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_IN_SCADA_INFO stuIn = new NET_IN_SCADA_INFO();
    public NET_OUT_SCADA_INFO stuOut = new NET_OUT_SCADA_INFO();
}