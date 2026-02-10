package com.hikvision.netsdk;

public class NET_DVR_SCREEN_FILE_INFO extends NET_DVR_CONFIG {
    public byte byDocumentFormat;
    public byte byFileType;
    public byte byPictureFormat;
    public byte byVideoFormat;
    public int dwFileIndex;
    public int dwFileSize;
    public int dwPPTPage;
    public byte[] byFileName = new byte[256];
    public byte[] byOtherFileFormat = new byte[8];
    public byte[] byRes1 = new byte[56];
}