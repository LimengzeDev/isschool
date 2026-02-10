package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_TRAFFIC_TOUR_SCENE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPlateHintNum;
    public byte[][] szPlateHints = (byte[][]) Array.newInstance(byte.class, 8, 128);
}