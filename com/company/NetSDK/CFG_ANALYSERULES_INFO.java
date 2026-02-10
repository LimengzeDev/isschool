package com.company.NetSDK;

import java.io.Serializable;

public class CFG_ANALYSERULES_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRuleCount;
    public Object[] pIvsRuleBuf;
    public CFG_RULE_INFO[] pRuleBuf;

    public CFG_ANALYSERULES_INFO(int i) {
        this.nRuleCount = i;
        this.pRuleBuf = new CFG_RULE_INFO[i];
        this.pIvsRuleBuf = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pRuleBuf[i2] = new CFG_RULE_INFO();
        }
    }
}