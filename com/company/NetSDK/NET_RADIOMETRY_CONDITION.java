package com.company.NetSDK;

import java.io.Serializable;

public class NET_RADIOMETRY_CONDITION implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nMeterType;
    public int nPresetId;
    public int nRuleId;
    public byte[] szName = new byte[64];
}