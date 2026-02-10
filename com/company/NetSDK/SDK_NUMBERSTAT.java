package com.company.NetSDK;

import java.io.Serializable;

public class SDK_NUMBERSTAT implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAvgInside;
    public int nChannelID;
    public int nEnteredSubTotal;
    public int nEnteredWithHelmet;
    public int nEnteredWithoutHelmet;
    public int nExitedSubtotal;
    public int nExitedWithHelmet;
    public int nExitedWithoutHelmet;
    public int nMaxInside;
    public byte[] szRuleName = new byte[32];
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
}