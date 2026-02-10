package com.company.NetSDK;

import java.io.Serializable;

public class CFG_FACERECOGNITION_SCENCE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byFaceAngleDown;
    public byte byFaceAngleLeft;
    public byte byFaceAngleRight;
    public byte byFaceAngleUp;
    public double dbCameraDistance;
    public double dbCameraHeight;
    public int emDetectType;
    public int nMainDirection;
    public CFG_POLYGON[] stuMainDirection = new CFG_POLYGON[20];

    public CFG_FACERECOGNITION_SCENCE_INFO() {
        for (int i = 0; i < 20; i++) {
            this.stuMainDirection[i] = new CFG_POLYGON();
        }
    }
}