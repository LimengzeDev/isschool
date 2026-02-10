package com.company.NetSDK;

import java.io.Serializable;

public class CFG_OSD_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abShowEnable;
    public boolean bShowEnable;
    public CFG_RGBA stuFrontColor = new CFG_RGBA();
    public CFG_RGBA stuBackColor = new CFG_RGBA();
    public CFG_RECT stuRect = new CFG_RECT();
}