package com.company.NetSDK;

import java.io.Serializable;

public class CFG_FISH_EYE implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byCalibrateMode;
    public byte byPlaceHolder;
    public float fDirection;
    public int nRadius;
    public CFG_POLYGON stuCenterPoint = new CFG_POLYGON();
}