package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class AV_CFG_Raid implements Serializable {
    private static final long serialVersionUID = 1;
    public int nLevel;
    public int nMemberNum;
    public byte[] szName = new byte[64];
    public byte[][] szMembers = (byte[][]) Array.newInstance(byte.class, 32, 260);
}