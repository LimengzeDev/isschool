package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_USER_MNG_GETCAPS implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAccountLimitation;
    public boolean bIndividualAccessFilter;
    public int dwMaxPageSize;
    public int nCombine;
    public int nMaxPwdLen;
    public int nMinPwdLen;
    public byte[] szType = new byte[128];
    public byte[] szCharList = new byte[128];
}