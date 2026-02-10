package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class CFG_PTZ_PROTOCOL_CAPS_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bAux;
    public boolean bWiper;
    public byte[][] szAuxs = (byte[][]) Array.newInstance(byte.class, 32, 32);
}