package com.company.NetSDK;

import java.io.Serializable;

public class NET_COMPOSITECHANNEL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelNum;
    public int nCompositeChannelMode;
    public byte[] szCourseName = new byte[128];
    public byte[] szTeacherName = new byte[64];
    public boolean[] bCanStream = new boolean[64];
}