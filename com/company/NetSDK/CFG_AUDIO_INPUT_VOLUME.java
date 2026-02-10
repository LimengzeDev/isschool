package com.company.NetSDK;

import java.io.Serializable;

public class CFG_AUDIO_INPUT_VOLUME implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAudioInputCount;
    public byte[] szAudioInputVolume = new byte[32];
}