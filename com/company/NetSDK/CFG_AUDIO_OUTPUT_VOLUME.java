package com.company.NetSDK;

import java.io.Serializable;

public class CFG_AUDIO_OUTPUT_VOLUME implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAudioOutputCount;
    public byte[] szAudioOutputVolume = new byte[16];
}