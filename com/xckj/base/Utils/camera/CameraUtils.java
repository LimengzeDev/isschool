package com.xckj.base.Utils.camera;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.hardware.Camera;
import com.xckj.base.Utils.SPUtils;

final class CameraUtils {
    static final String CAMERA_AROUND = "camera_around";
    private static final String CAMERA_FLASH = "camera_flash";

    private CameraUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getCameraFlash(Context context) {
        return ((Integer) SPUtils.get(context, CAMERA_FLASH, 0)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setCameraFlash(Context context, int i) {
        SPUtils.put(context, CAMERA_FLASH, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSupportFrontCamera() {
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSupportFlashCamera(Context context) {
        FeatureInfo[] systemAvailableFeatures;
        synchronized (context.getApplicationContext()) {
            systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        }
        if (systemAvailableFeatures == null) {
            return false;
        }
        for (FeatureInfo featureInfo : systemAvailableFeatures) {
            if ("android.hardware.camera.flash".equals(featureInfo.name)) {
                return true;
            }
        }
        return false;
    }
}