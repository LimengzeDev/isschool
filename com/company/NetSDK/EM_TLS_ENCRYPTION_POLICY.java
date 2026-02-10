package com.company.NetSDK;

import java.io.Serializable;

public class EM_TLS_ENCRYPTION_POLICY implements Serializable {
    public static final int EM_TLS_ENCRYPTION_COMPULSIVE = 1;
    public static final int EM_TLS_ENCRYPTION_NOTLS = 2;
    public static final int EM_TLS_ENCRYPTION_SELFADAPTION = 0;
    public static final int EM_TLS_ENCRYPTION_SIGNAL_TLS = 3;
    private static final long serialVersionUID = 1;
}