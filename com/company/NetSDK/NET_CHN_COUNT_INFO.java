package com.company.NetSDK;

import java.io.Serializable;

public class NET_CHN_COUNT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCurLocal;
    public int nCurRemote;
    public int nCurTotal;
    public int nMaxLocal;
    public int nMaxRemote;
    public int nMaxTotal;
}