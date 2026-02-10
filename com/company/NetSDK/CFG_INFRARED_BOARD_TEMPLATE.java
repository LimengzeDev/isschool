package com.company.NetSDK;

import java.io.Serializable;

public class CFG_INFRARED_BOARD_TEMPLATE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCategory;
    public int nID;
    public int nKeyNum;
    public char[] szName = new char[64];
    public CFG_INFRARED_KEY[] stuKeys = new CFG_INFRARED_KEY[128];

    public CFG_INFRARED_BOARD_TEMPLATE() {
        for (int i = 0; i < 128; i++) {
            this.stuKeys[i] = new CFG_INFRARED_KEY();
        }
    }
}