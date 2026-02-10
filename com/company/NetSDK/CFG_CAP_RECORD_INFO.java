package com.company.NetSDK;

import java.io.Serializable;

public class CFG_CAP_RECORD_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bSupportExtraRecordMode;
    public boolean bSupportHoliday;
    public int dwMaxPreRecordTime;
    public int dwMaxRemoteBitrate;
    public int dwMaxRemoteRawBitrate;
    public int dwMaxStreams;
}