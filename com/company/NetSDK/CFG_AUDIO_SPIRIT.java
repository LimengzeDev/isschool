package com.company.NetSDK;

import java.io.Serializable;

public class CFG_AUDIO_SPIRIT implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nAudioLimit;
    public int nChannelCount;
    public int nDelayTime;
    public CFG_AUDIO_SPIRIT_CHANNEL[] stuChannels;
    public CFG_AUDIO_SPIRIT_LINKAGE stuLinkage = new CFG_AUDIO_SPIRIT_LINKAGE();

    public CFG_AUDIO_SPIRIT(int i) {
        this.nChannelCount = i;
        this.stuChannels = new CFG_AUDIO_SPIRIT_CHANNEL[i];
        for (int i2 = 0; i2 < this.nChannelCount; i2++) {
            this.stuChannels[i2] = new CFG_AUDIO_SPIRIT_CHANNEL();
        }
    }
}