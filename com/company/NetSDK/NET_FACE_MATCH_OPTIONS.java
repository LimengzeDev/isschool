package com.company.NetSDK;

import java.io.Serializable;

public class NET_FACE_MATCH_OPTIONS implements Serializable {
    private static final long serialVersionUID = 1;
    public int emMode;
    public int nAccuracy;
    public int nAreaNum;
    public int nMatchImportant;
    public int nMaxCandidate;
    public int nSimilarity;
    public int[] szAreas = new int[8];
}