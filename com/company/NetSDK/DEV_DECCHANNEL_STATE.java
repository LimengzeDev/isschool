package com.company.NetSDK;

import java.io.Serializable;

public class DEV_DECCHANNEL_STATE implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byChnState;
    public byte byDecoderID;
    public byte byFrame;
    public int nChannelFLux;
    public int nDecodeFlux;
    public byte[] szResolution = new byte[16];
}