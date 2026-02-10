package com.company.NetSDK;

import java.io.Serializable;

public class CFG_LOWER_MATRIX_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nOutputCount;
    public CFG_LOWER_MATRIX_OUTPUT[] stuOutputs = new CFG_LOWER_MATRIX_OUTPUT[32];

    public CFG_LOWER_MATRIX_INFO() {
        for (int i = 0; i < 32; i++) {
            this.stuOutputs[i] = new CFG_LOWER_MATRIX_OUTPUT();
        }
    }
}