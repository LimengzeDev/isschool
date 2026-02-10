package com.company.NetSDK;

import java.io.Serializable;

public class SDKDEV_DSP_ENCODECAP implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bEncodeCap;
    public int dwEncodeModeMask;
    public int dwImageSizeMask;
    public int dwMaxEncodePower;
    public int dwStreamCap;
    public int dwVideoStandardMask;
    public short wChannelMaxSetSync;
    public short wMaxSupportChannel;
    public int[] dwImageSizeMask_Assi = new int[32];
    public byte[] bMaxFrameOfImageSize = new byte[32];
}