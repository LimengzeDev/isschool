package com.company.NetSDK;

import java.io.Serializable;

public class CFG_COMPOSE_CHANNEL implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSplitMode;
    public int nChannelCount;
    public int[] szChannelCombination = new int[256];
}