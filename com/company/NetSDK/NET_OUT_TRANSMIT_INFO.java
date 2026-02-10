package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_TRANSMIT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwOutBinLen;
    public int dwOutBufferSize;
    public int dwOutJsonLen;
    public byte[] szOutBuffer;
}