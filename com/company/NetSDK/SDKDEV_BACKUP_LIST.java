package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_BACKUP_LIST implements Serializable {
    private static final long serialVersionUID = 1;
    public int nBackupDevNum;
    public byte[][] szBackupDevNames = (byte[][]) Array.newInstance(byte.class, 16, 32);
}