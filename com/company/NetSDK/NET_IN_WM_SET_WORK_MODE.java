package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_WM_SET_WORK_MODE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emMode;
    public int nChannel;
    public int nWindow;
    public String pszCompositeID;
}