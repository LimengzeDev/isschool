package com.company.NetSDK;

import java.io.Serializable;

public class CFG_LIGHTGROUPS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bExternalDetection;
    public boolean bSwingDetection;
    public int nDirection;
    public int nLightGroupId;
    public int nLightNum;
    public CFG_RECT stuLightLocation = new CFG_RECT();
    public CFG_LIGHTATTRIBUTE[] stuLightAtrributes = new CFG_LIGHTATTRIBUTE[8];

    public CFG_LIGHTGROUPS() {
        for (int i = 0; i < 8; i++) {
            this.stuLightAtrributes[i] = new CFG_LIGHTATTRIBUTE();
        }
    }
}