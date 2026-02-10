package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_POINT_LIST_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public NET_IN_SCADA_POINT_LIST_INFO stuIn = new NET_IN_SCADA_POINT_LIST_INFO();
    public NET_OUT_SCADA_POINT_LIST_INFO stuOut = new NET_OUT_SCADA_POINT_LIST_INFO();
}