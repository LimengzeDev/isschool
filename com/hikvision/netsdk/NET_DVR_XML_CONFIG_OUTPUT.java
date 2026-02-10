package com.hikvision.netsdk;

public class NET_DVR_XML_CONFIG_OUTPUT extends NET_DVR_CONFIG {
    public int dwReturnedXMLSize;
    public byte[] lpOutBuffer = new byte[10240];
    public byte[] lpStatusBuffer = new byte[10240];
    public byte[] byRes = new byte[32];
    public int dwOutBufferSize = 10240;
    public int dwStatusSize = 10240;
}