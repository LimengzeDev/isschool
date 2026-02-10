package com.company.NetSDK;

import java.io.Serializable;

public class FIND_RECORD_VIDEO_TALK_CONTACT_CONDITION implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bVTShortNumberEnable;
    public byte[] szVTShortNumber = new byte[32];
}