package com.company.NetSDK;

import java.io.Serializable;

public class NET_CALLBACK_DATA implements Serializable {
    private static final long serialVersionUID = 1;
    public long lOperateHandle;
    public int nResultCode;
    public int nRetLen;
    public char[] pBuf;
    public long userdata;
}