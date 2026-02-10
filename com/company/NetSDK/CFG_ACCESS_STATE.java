package com.company.NetSDK;

import java.io.Serializable;

public class CFG_ACCESS_STATE implements Serializable {
    public static final int ACCESS_STATE_CLOSEALWAYS = 1;
    public static final int ACCESS_STATE_NOPERSONNC = 3;
    public static final int ACCESS_STATE_NOPERSONNO = 4;
    public static final int ACCESS_STATE_NORMAL = 0;
    public static final int ACCESS_STATE_OPENALWAYS = 2;
    private static final long serialVersionUID = 1;
}