package com.hikvision.netsdk;

public class EAP_PEAP {
    public byte byAuthType;
    public byte byEapolVersion;
    public byte byPeapLabel;
    public byte byPeapVersion;
    public byte[] byAnonyIdentity = new byte[32];
    public byte[] byUserName = new byte[32];
    public byte[] byPassword = new byte[32];
}