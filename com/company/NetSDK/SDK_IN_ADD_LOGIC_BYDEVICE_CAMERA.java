package com.company.NetSDK;

import java.io.Serializable;

public class SDK_IN_ADD_LOGIC_BYDEVICE_CAMERA implements Serializable {
    private static final long serialVersionUID = 1;
    public int nCameraCount;
    public SDK_LOGIC_BYDEVICE_ADD_CAMERA_PARAM[] pCameras;
    public byte[] pszDeviceID = new byte[128];
    public SDK_REMOTE_DEVICE stuRemoteDevice = new SDK_REMOTE_DEVICE();

    public SDK_IN_ADD_LOGIC_BYDEVICE_CAMERA(int i) {
        this.nCameraCount = i;
        this.pCameras = new SDK_LOGIC_BYDEVICE_ADD_CAMERA_PARAM[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pCameras[i2] = new SDK_LOGIC_BYDEVICE_ADD_CAMERA_PARAM();
        }
    }
}