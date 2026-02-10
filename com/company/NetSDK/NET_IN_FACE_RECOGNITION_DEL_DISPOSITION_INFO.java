package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_FACE_RECOGNITION_DEL_DISPOSITION_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nDispositionChnNum;
    public byte[] szGroupId = new byte[64];
    public int[] nDispositionChn = new int[1024];
}