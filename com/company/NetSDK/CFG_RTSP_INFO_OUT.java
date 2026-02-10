package com.company.NetSDK;

import java.io.Serializable;

public class CFG_RTSP_INFO_OUT implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public boolean bHttpEnable;
    public int nHttpPort;
    public int nPort;
    public int nRtpEndPort;
    public int nRtpStartPort;
}