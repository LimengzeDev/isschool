package com.hikvision.netsdk;

import java.lang.reflect.Array;

public class WEP {
    public int dwActive;
    public int dwAuthentication;
    public int dwKeyLength;
    public int dwKeyType;
    public byte[][] sKeyInfo = (byte[][]) Array.newInstance(byte.class, 4, 33);
}