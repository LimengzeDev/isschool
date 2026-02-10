package com.company.NetSDK;

import java.io.Serializable;

public class CITIZEN_PICTURE_COMPARE_IMAGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwFileLenth;
    public int dwOffSet;
    public short wHeight;
    public short wWidth;

    public String toString() {
        return "CITIZEN_PICTURE_COMPARE_IMAGE_INFO{dwOffSet=" + this.dwOffSet + ", dwFileLenth=" + this.dwFileLenth + ", wWidth=" + ((int) this.wWidth) + ", wHeight=" + ((int) this.wHeight) + '}';
    }
}