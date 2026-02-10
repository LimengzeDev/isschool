package com.hikvision.netsdk;

public class NET_DVR_QUERY_DDNS_COND extends NET_DVR_ADDR_QUERY_COND {
    public byte[] szResolveSvrAddr = new byte[64];
    public byte[] szDevNickName = new byte[64];
    public byte[] szDevSerial = new byte[48];
    public byte[] szClientVersion = new byte[64];
}