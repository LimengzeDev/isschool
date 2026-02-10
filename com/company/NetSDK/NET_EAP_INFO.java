package com.company.NetSDK;

import java.io.Serializable;

public class NET_EAP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAuthType;
    public int emMethod;
    public byte[] szIdentity = new byte[64];
    public byte[] szAnonymousID = new byte[64];
    public byte[] szPassword = new byte[64];
    public byte[] szCaCert = new byte[512];
    public byte[] szUserCert = new byte[512];
}