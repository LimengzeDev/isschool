package com.company.NetSDK;

import java.io.Serializable;

public class CFG_COMMGLOBAL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public boolean bSceneEnable;
    public int emCurrentScene;
    public int nSceneCount;
    public CFG_SCENE_INFO[] stuScense = new CFG_SCENE_INFO[8];

    public CFG_COMMGLOBAL_INFO(int i) {
        for (int i2 = 0; i2 < 8; i2++) {
            this.stuScense[i2] = new CFG_SCENE_INFO(i);
        }
    }
}