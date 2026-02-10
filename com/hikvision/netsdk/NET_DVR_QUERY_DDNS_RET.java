package com.hikvision.netsdk;

public class NET_DVR_QUERY_DDNS_RET extends NET_DVR_ADDR_QUERY_RET {
    public byte[] szDevIP = new byte[48];
    public int wCmdPort;
    public int wHttpPort;
}