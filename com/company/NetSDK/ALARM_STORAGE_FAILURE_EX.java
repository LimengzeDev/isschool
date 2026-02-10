package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_STORAGE_FAILURE_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public int emError;
    public int nAction;
    public byte[] szName = new byte[128];
    public byte[] szDevice = new byte[128];
    public byte[] szGroup = new byte[128];
    public byte[] szPath = new byte[260];
}