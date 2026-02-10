package com.company.NetSDK;

import java.io.Serializable;

public class DEV_EVENT_AUDIO_INTENSITY_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public double PTS;
    public int nAction;
    public int nChannelID;
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public AUDIO_INTENSITY_MESSAGE_INFO stuAudioIntensityInfo = new AUDIO_INTENSITY_MESSAGE_INFO();
}