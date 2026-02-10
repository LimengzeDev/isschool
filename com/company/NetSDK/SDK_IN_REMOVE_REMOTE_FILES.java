package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_REMOVE_REMOTE_FILES implements Serializable {
    private static final long serialVersionUID = 1;
    public int nFileCount;
    public String[] pszPath;

    public SDK_IN_REMOVE_REMOTE_FILES(int i) {
        this.nFileCount = i;
        this.pszPath = new String[i];
    }
}