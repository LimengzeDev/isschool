package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_CAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_IN_SCADA_CAPS stuIn = new NET_IN_SCADA_CAPS();
    public NET_OUT_SCADA_CAPS stuOut = new NET_OUT_SCADA_CAPS();
}