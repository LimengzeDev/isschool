package com.hikvision.netsdk;

public class EAP_TTLS {
    public byte byAuthType;
    public byte byEapolVersion;
    public byte[] byAnonyIdentity = new byte[32];
    public byte[] byUserName = new byte[32];
    public byte[] byPassword = new byte[32];
}