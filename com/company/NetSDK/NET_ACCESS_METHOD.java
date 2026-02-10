package com.company.NetSDK;

import java.io.Serializable;

public class NET_ACCESS_METHOD implements Serializable {
    public static final int NET_ACCESS_METHOD_CARD = 1;
    public static final int NET_ACCESS_METHOD_FINGERPRINT = 3;
    public static final int NET_ACCESS_METHOD_PASSWORD = 2;
    public static final int NET_ACCESS_METHOD_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}