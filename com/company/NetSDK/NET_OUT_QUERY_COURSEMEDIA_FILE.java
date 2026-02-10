package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_QUERY_COURSEMEDIA_FILE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCountResult;
    public NET_COURSEMEDIA_FILE_INFO[] stuCourseMediaFile = new NET_COURSEMEDIA_FILE_INFO[64];

    public NET_OUT_QUERY_COURSEMEDIA_FILE() {
        for (int i = 0; i < 64; i++) {
            this.stuCourseMediaFile[i] = new NET_COURSEMEDIA_FILE_INFO();
        }
    }
}