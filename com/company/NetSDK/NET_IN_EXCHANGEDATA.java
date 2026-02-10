package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_EXCHANGEDATA implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bFlag;
    public int nChannel;
    public int nCollectTime;
    public int nSendDataLength;
    public char[] pSendData;
}