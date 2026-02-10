package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_QUERY_COURSEMEDIA_FILEOPEN implements Serializable {
    private static final long serialVersionUID = 1;
    public int emCourseLockType;
    public int emCourseRecordType;
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
    public byte[] szKeyWord = new byte[128];
}