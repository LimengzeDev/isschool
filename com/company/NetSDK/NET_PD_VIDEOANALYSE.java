package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_PD_VIDEOANALYSE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bSupport;
    public byte[][] szSupportScenes = (byte[][]) Array.newInstance(byte.class, 32, 64);
    public byte[][] SupportRules = (byte[][]) Array.newInstance(byte.class, 64, 64);
}