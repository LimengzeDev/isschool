package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DOOR_BELLSOUND_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bSilenceEnable;
    public int nRingVolume;
    public byte[] szRingFile = new byte[64];
}