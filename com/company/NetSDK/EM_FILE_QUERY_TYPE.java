package com.company.NetSDK;

import java.io.Serializable;

public class EM_FILE_QUERY_TYPE implements Serializable {
    public static final int SDK_FILE_QUERY_ATM = 1;
    public static final int SDK_FILE_QUERY_ATMTXN = 2;
    public static final int SDK_FILE_QUERY_FACE = 3;
    public static final int SDK_FILE_QUERY_FACE_DETECTION = 6;
    public static final int SDK_FILE_QUERY_FILE = 4;
    public static final int SDK_FILE_QUERY_FILE_EX = 16;
    public static final int SDK_FILE_QUERY_IVS_EVENT = 7;
    public static final int SDK_FILE_QUERY_TRAFFICCAR = 0;
    public static final int SDK_FILE_QUERY_TRAFFICCAR_EX = 5;
    private static final long serialVersionUID = 1;
}