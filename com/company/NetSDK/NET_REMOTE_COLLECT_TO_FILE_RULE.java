package com.company.NetSDK;

import java.io.Serializable;

public class NET_REMOTE_COLLECT_TO_FILE_RULE implements Serializable {
    private static final long serialVersionUID = 1;
    public int emDstPortFilter;
    public int emLevel;
    public int emSrcPortFilter;
    public int emType;
    public int nDstPortNum;
    public int nSrcPortNum;
    public byte[] szNetworkCard = new byte[128];
    public int[] nSrcPorts = new int[16];
    public int[] nDstPorts = new int[16];
}