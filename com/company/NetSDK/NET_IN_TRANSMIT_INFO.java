package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_TRANSMIT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwInBinBufferSize;
    public int dwInJsonBufferSize;
    public int emType;
    public byte[] szInBinBuffer;
    public byte[] szInJsonBuffer;
}