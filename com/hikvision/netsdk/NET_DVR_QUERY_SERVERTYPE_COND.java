package com.hikvision.netsdk;

public class NET_DVR_QUERY_SERVERTYPE_COND extends NET_DVR_ADDR_QUERY_COND {
    public int wSvrType;
    public byte[] szSvrAddr = new byte[64];
    public byte[] szClientVersion = new byte[64];
}