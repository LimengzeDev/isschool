package com.company.NetSDK;

import java.io.Serializable;

public class CFG_CALIBRATEBOX_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public float fRatio;
    public CFG_POLYGON stuCenterPoint = new CFG_POLYGON();
}