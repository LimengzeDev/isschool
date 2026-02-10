package com.company.NetSDK;

import java.io.Serializable;

public class CFG_RULE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwRuleType;
    public int nRuleSize;
    public CFG_RULE_COMM_INFO stuRuleCommInfo = new CFG_RULE_COMM_INFO();
}