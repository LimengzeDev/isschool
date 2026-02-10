package com.company.NetSDK;

import java.io.Serializable;

public class EM_PUSH_GATEWAY_TYPE implements Serializable {
    public static final int EM_PUSH_GATEWAY_TYPE_ANDROID_GCM = 4;
    public static final int EM_PUSH_GATEWAY_TYPE_ANDROID_JPUSH = 3;
    public static final int EM_PUSH_GATEWAY_TYPE_ANDROID_SDKPUSH = 2;
    public static final int EM_PUSH_GATEWAY_TYPE_APPLE_PUSH = 1;
    public static final int EM_PUSH_GATEWAY_TYPE_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}