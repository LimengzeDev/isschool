package com.company.NetSDK;

import java.io.Serializable;

public class MEDIAFILE_FACE_DETECTION_DETAIL_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public long dwFrameSequence;
    public long dwObjectId;
    public NET_TIME_EX stTime = new NET_TIME_EX();
}