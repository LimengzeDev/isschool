package com.company.NetSDK;

import java.io.Serializable;

public class DEV_ACCESS_CTL_CUSTOM_WORKER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bPersonStatus;
    public int emSex;
    public byte[] szRole = new byte[32];
    public byte[] szProjectNo = new byte[32];
    public byte[] szProjectName = new byte[64];
    public byte[] szBuilderName = new byte[64];
    public byte[] szBuilderID = new byte[32];
    public byte[] szBuilderType = new byte[32];
    public byte[] szBuilderTypeID = new byte[8];
    public byte[] szPictureID = new byte[64];
    public byte[] szContractID = new byte[16];
    public byte[] szWorkerTypeID = new byte[8];
    public byte[] szWorkerTypeName = new byte[32];
}