package com.company.NetSDK;

import java.io.Serializable;

public class NET_SILENCE_CHANNEL implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMatrix;
    public int nOutChannel;
    public int[] nOutPutChannel = new int[8];
}