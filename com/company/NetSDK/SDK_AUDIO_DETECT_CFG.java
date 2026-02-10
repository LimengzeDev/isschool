package com.company.NetSDK;

import java.io.Serializable;

public class SDK_AUDIO_DETECT_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int AlarmNum;
    public SDK_AUDIO_DETECT_INFO[] AudioDetectAlarm = new SDK_AUDIO_DETECT_INFO[16];

    public SDK_AUDIO_DETECT_CFG() {
        for (int i = 0; i < 16; i++) {
            this.AudioDetectAlarm[i] = new SDK_AUDIO_DETECT_INFO();
        }
    }
}