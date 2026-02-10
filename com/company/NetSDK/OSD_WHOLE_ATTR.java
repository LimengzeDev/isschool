package com.company.NetSDK;

import java.io.Serializable;

public class OSD_WHOLE_ATTR implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bLoneVehicle;
    public boolean bNewLine;
    public boolean bPositionAsBlackRegion;
    public CFG_RECT stPostion = new CFG_RECT();
}