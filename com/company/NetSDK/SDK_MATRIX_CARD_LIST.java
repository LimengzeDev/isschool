package com.company.NetSDK;

import java.io.Serializable;

public class SDK_MATRIX_CARD_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCount;
    public SDK_MATRIX_CARD[] stuCards = new SDK_MATRIX_CARD[128];

    public SDK_MATRIX_CARD_LIST() {
        for (int i = 0; i < 128; i++) {
            this.stuCards[i] = new SDK_MATRIX_CARD();
        }
    }
}