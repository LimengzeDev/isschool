package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_BACKUP_VIDEO_FORMAT implements Serializable {
    private static final long serialVersionUID = 1;
    public byte backupVideoFormat;
    public byte[] password = new byte[6];
}