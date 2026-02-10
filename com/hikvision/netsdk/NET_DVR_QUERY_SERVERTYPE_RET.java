package com.hikvision.netsdk;

public class NET_DVR_QUERY_SERVERTYPE_RET extends NET_DVR_ADDR_QUERY_RET {
    public byte[] szSvrAddr = new byte[64];
    public int wSvrPort;
}