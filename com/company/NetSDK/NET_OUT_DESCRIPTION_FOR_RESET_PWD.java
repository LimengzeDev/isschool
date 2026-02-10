package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_DESCRIPTION_FOR_RESET_PWD implements Serializable {
    private static final long serialVersionUID = 1;
    public int nQrCodeLen;
    public int nQrCodeLenRet;
    public byte[] pQrCode;
    public byte[] szCellPhone = new byte[32];
    public byte[] szMailAddr = new byte[64];

    public NET_OUT_DESCRIPTION_FOR_RESET_PWD(int i) {
        this.nQrCodeLen = i;
        if (i > 0) {
            this.pQrCode = new byte[i];
        }
    }
}