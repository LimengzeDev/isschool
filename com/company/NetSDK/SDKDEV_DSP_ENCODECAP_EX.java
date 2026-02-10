package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_DSP_ENCODECAP_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bEncodeCap;
    public int dwEncodeModeMask;
    public int dwExtraStream;
    public int dwImageSizeMask;
    public int dwMaxEncodePower;
    public int dwStreamCap;
    public int dwVideoStandardMask;
    public short wChannelMaxSetSync;
    public short wMaxSupportChannel;
    public int[][] dwImageSizeMask_Assi = (int[][]) Array.newInstance(int.class, 3, 64);
    public byte[] bMaxFrameOfImageSize = new byte[32];
    public int[] dwCompression = new int[3];
}