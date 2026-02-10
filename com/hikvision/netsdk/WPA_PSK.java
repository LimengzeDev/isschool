package com.hikvision.netsdk;

public class WPA_PSK {
    public byte byEncryptType;
    public byte byKeyType;
    public int dwKeyLength;
    public byte[] sKeyInfo = new byte[63];
    public byte[] sNewKeyInfo = new byte[68];
}