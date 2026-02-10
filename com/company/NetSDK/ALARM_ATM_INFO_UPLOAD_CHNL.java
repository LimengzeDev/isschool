package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_ATM_INFO_UPLOAD_CHNL implements Serializable {
    private static final long serialVersionUID = 1;
    public int emTradeType;
    public int nAmount;
    public int nChannel;
    public byte[] szATMID = new byte[32];
    public byte[] szCardNo = new byte[32];
    public byte[] szTradetime = new byte[32];
}