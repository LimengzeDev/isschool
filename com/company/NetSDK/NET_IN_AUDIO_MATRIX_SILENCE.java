package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_AUDIO_MATRIX_SILENCE implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nListCount;
    public NET_SILENCE_CHANNEL[] stSlienceChannel;

    public NET_IN_AUDIO_MATRIX_SILENCE(int i) {
        this.nListCount = i;
        if (i > 0) {
            this.stSlienceChannel = new NET_SILENCE_CHANNEL[i];
            for (int i2 = 0; i2 < this.nListCount; i2++) {
                this.stSlienceChannel[i2] = new NET_SILENCE_CHANNEL();
            }
        }
    }
}