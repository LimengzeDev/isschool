package com.company.NetSDK;

import java.io.Serializable;

public class CFG_VIDEOENC_OPT implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean abAudioAdd;
    public boolean abAudioEnable;
    public boolean abAudioFormat;
    public boolean abSnapEnable;
    public boolean abVideoEnable;
    public boolean bAudioAddEnable;
    public boolean bAudioEnable;
    public boolean bSnapEnable;
    public boolean bVideoEnable;
    public CFG_VIDEO_FORMAT stuVideoFormat = new CFG_VIDEO_FORMAT();
    public CFG_AUDIO_ENCODE_FORMAT stuAudioFormat = new CFG_AUDIO_ENCODE_FORMAT();
}