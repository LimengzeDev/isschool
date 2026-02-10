package com.company.NetSDK;

import java.io.Serializable;

public class NET_UPLOAD_PROCESS_STATUS implements Serializable {
    public static final int NET_UPLOAD_PROCESS_STATUS_CANCEL = 3;
    public static final int NET_UPLOAD_PROCESS_STATUS_COMPLETE = 1;
    public static final int NET_UPLOAD_PROCESS_STATUS_FAILED = 2;
    public static final int NET_UPLOAD_PROCESS_STATUS_UPLOADING = 0;
    private static final long serialVersionUID = 1;
}