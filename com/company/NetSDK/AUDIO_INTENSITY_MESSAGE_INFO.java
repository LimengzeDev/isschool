package com.company.NetSDK;

import java.io.Serializable;

public class AUDIO_INTENSITY_MESSAGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szType = new byte[128];
    public byte[] szContent = new byte[128];
}