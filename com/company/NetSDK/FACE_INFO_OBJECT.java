package com.company.NetSDK;

import java.io.Serializable;

public class FACE_INFO_OBJECT implements Serializable {
    private static final long serialVersionUID = 1;
    public int emBeard;
    public int emComplexion;
    public int emEmotion;
    public int emEye;
    public int emGlasses;
    public int emMask;
    public int emMouth;
    public int emSex;
    public int nAge;
    public int nAttractive;
    public int nFaceAlignScore;
    public int nFaceClarity;
    public int nFaceQuality;
    public IMAGE_INFO stuImageInfo = new IMAGE_INFO();
    public NET_EULER_ANGLE stuFaceCaptureAngle = new NET_EULER_ANGLE();
}