package com.company.NetSDK;

import java.io.Serializable;

public class CFG_CALIBRATEAREA_SCENE_UNIT implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCalibrateAreaNum;
    public CFG_CALIBRATEAREA_INFO[] stuCalibrateArea = new CFG_CALIBRATEAREA_INFO[10];

    public CFG_CALIBRATEAREA_SCENE_UNIT() {
        for (int i = 0; i < 10; i++) {
            this.stuCalibrateArea[i] = new CFG_CALIBRATEAREA_INFO();
        }
    }
}