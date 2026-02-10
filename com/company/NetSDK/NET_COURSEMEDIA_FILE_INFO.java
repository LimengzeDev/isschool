package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_COURSEMEDIA_FILE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannelNum;
    public int nID;
    public NET_COURSE_INFO stuCourseInfo = new NET_COURSE_INFO();
    public int[] nRecordNum = new int[64];
    public NET_RECORD_INFO[][] stuRecordInfo = (NET_RECORD_INFO[][]) Array.newInstance(NET_RECORD_INFO.class, 64, 16);

    public NET_COURSEMEDIA_FILE_INFO() {
        for (int i = 0; i < 64; i++) {
            for (int i2 = 0; i2 < 16; i2++) {
                this.stuRecordInfo[i][i2] = new NET_RECORD_INFO();
            }
        }
    }
}