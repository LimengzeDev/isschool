package com.company.NetSDK;

import java.io.Serializable;

public class MEDIAFILE_FACE_DETECTION_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bDetailEnable;
    public int emPicType;
    public int nChannelID;
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
    public MEDIAFILE_FACE_DETECTION_DETAIL_PARAM stuDetail = new MEDIAFILE_FACE_DETECTION_DETAIL_PARAM();
}