package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_IN_MONITORWALL_GET_COLL_SCHD implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAllCollections;
    public int nCollectionNum;
    public int nMonitorWallID;
    public byte[][] szCollections = (byte[][]) Array.newInstance(byte.class, 64, 64);
}