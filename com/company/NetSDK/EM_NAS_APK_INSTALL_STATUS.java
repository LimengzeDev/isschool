package com.company.NetSDK;

import java.io.Serializable;

public class EM_NAS_APK_INSTALL_STATUS implements Serializable {
    public static final int EM_NAS_APK_INSTALL_STATUS_FAILED = 1;
    public static final int EM_NAS_APK_INSTALL_STATUS_INSTALLING = 3;
    public static final int EM_NAS_APK_INSTALL_STATUS_SUCCEED = 2;
    public static final int EM_NAS_APK_INSTALL_STATUS_UNKNOWN = 0;
    private static final long serialVersionUID = 1;
}