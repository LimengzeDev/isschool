package com.xckj.base.Utils.camera;

import android.app.Application;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.util.Log;
import android.widget.TextView;
import com.xckj.base.R;
import com.xckj.base.Utils.ToastUtil;
import java.util.ArrayList;
import java.util.List;

public final class CameraManager {
    private static volatile CameraManager INSTANCE;
    private int cameraFacing;
    private int cameraFacingIndex = -1;
    private int cameraFlash;
    private int cameraType;
    private Application context;
    private boolean isSupportFlashCamera;
    private boolean isSupportFrontCamera;
    private Camera mCamera;
    private MediaRecorder mMediaRecorder;
    private CamcorderProfile mProfile;
    private Camera.PreviewCallback previewCallback;

    private int clamp(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    private CameraManager(Application application, int i) {
        this.cameraFacing = 0;
        this.context = application;
        if (i >= 0) {
            this.cameraFacing = i;
        }
        this.isSupportFrontCamera = CameraUtils.isSupportFrontCamera();
        boolean isSupportFlashCamera = CameraUtils.isSupportFlashCamera(application);
        this.isSupportFlashCamera = isSupportFlashCamera;
        if (isSupportFlashCamera) {
            this.cameraFlash = CameraUtils.getCameraFlash(application);
        }
    }

    public static CameraManager getInstance(Application application, int i) {
        if (INSTANCE == null) {
            synchronized (CameraManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new CameraManager(application, i);
                }
            }
        }
        return INSTANCE;
    }

    public boolean openCamera(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.mCamera == null) {
            try {
                int i3 = this.cameraFacingIndex;
                if (i3 >= 0) {
                    this.mCamera = Camera.open(i3);
                    this.mProfile = CamcorderProfile.get(this.cameraFacingIndex, 1);
                } else {
                    this.mCamera = Camera.open(this.cameraFacing);
                    this.mProfile = CamcorderProfile.get(this.cameraFacing, 1);
                }
                this.mCamera.setDisplayOrientation(90);
                this.mCamera.setPreviewTexture(surfaceTexture);
                this.mCamera.setPreviewCallback(this.previewCallback);
                initCameraParameters(this.cameraFacing, i, i2);
                this.mCamera.startPreview();
            } catch (Exception e) {
                e.printStackTrace();
                Camera camera = this.mCamera;
                if (camera != null) {
                    camera.release();
                    this.mCamera = null;
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public void restartPreview() {
        Camera camera = this.mCamera;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getZoom() > 0) {
                parameters.setZoom(0);
                this.mCamera.setParameters(parameters);
            }
            this.mCamera.startPreview();
        } catch (Exception unused) {
            Camera camera2 = this.mCamera;
            if (camera2 != null) {
                camera2.release();
                this.mCamera = null;
            }
        }
    }

    private void initCameraParameters(int i, int i2, int i3) {
        Camera.Parameters parameters = this.mCamera.getParameters();
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes != null) {
            if (this.cameraType == 0) {
                if (supportedFocusModes.contains("continuous-picture")) {
                    parameters.setFocusMode("continuous-picture");
                }
            } else if (supportedFocusModes.contains("continuous-video")) {
                parameters.setFocusMode("continuous-video");
            }
        }
        parameters.setRotation(90);
        if (i == 0) {
            int i4 = this.cameraFlash;
            if (i4 == 0) {
                parameters.setFlashMode("auto");
            } else if (i4 == 1) {
                parameters.setFlashMode("torch");
            } else if (i4 == 2) {
                parameters.setFlashMode("off");
            }
        }
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        if (!isEmpty(supportedPictureSizes) && !isEmpty(supportedPreviewSizes) && !isEmpty(supportedVideoSizes)) {
            Camera.Size optimalSize = getOptimalSize(supportedPictureSizes, i2, i3);
            Camera.Size optimalSize2 = getOptimalSize(supportedPreviewSizes, i2, i3);
            Camera.Size optimalSize3 = getOptimalSize(supportedVideoSizes, i2, i3);
            parameters.setPictureSize(optimalSize.width, optimalSize.height);
            parameters.setPreviewSize(optimalSize2.width, optimalSize2.height);
            this.mProfile.videoFrameWidth = optimalSize3.width;
            this.mProfile.videoFrameHeight = optimalSize3.height;
        }
        this.mProfile.videoBitRate = 2500000;
        this.mCamera.setParameters(parameters);
    }

    public void closeCamera() {
        this.cameraType = 0;
        Camera camera = this.mCamera;
        if (camera != null) {
            try {
                camera.setPreviewCallback(null);
                this.mCamera.stopPreview();
                this.mCamera.release();
                this.mCamera = null;
            } catch (Exception unused) {
                Camera camera2 = this.mCamera;
                if (camera2 != null) {
                    camera2.release();
                    this.mCamera = null;
                }
            }
        }
    }

    private <E> boolean isEmpty(List<E> list) {
        return list == null || list.isEmpty();
    }

    private Camera.Size getOptimalSize(List<Camera.Size> list, int i, int i2) {
        int abs;
        float f = i2 / i;
        Camera.Size size = null;
        float f2 = Float.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        for (Camera.Size size2 : list) {
            float abs2 = Math.abs((size2.width / size2.height) - f);
            if (abs2 < f2) {
                i3 = Math.abs(i2 - size2.width);
                size = size2;
                f2 = abs2;
            } else if (abs2 == f2 && (abs = Math.abs(i2 - size2.width)) < i3) {
                size = size2;
                f2 = abs2;
                i3 = abs;
            }
        }
        return size;
    }

    public void handleZoom(boolean z) {
        Camera.Parameters parameters;
        Camera camera = this.mCamera;
        if (camera == null || (parameters = camera.getParameters()) == null || !parameters.isZoomSupported()) {
            return;
        }
        int maxZoom = parameters.getMaxZoom();
        int zoom = parameters.getZoom();
        if (z && zoom < maxZoom) {
            zoom++;
        } else if (zoom > 0) {
            zoom--;
        }
        parameters.setZoom(zoom);
        this.mCamera.setParameters(parameters);
    }

    public void changeCameraFacing(SurfaceTexture surfaceTexture, int i, int i2, TextView textView) {
        if (this.isSupportFrontCamera) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int numberOfCameras = Camera.getNumberOfCameras();
            for (int i3 = 0; i3 < numberOfCameras; i3++) {
                Camera.getCameraInfo(i3, cameraInfo);
                if (this.cameraFacing == 1) {
                    if (cameraInfo.facing == 0) {
                        closeCamera();
                        this.cameraFacing = 0;
                        this.cameraFacingIndex = i3;
                        openCamera(surfaceTexture, i, i2);
                        if (textView != null) {
                            textView.setVisibility(0);
                            return;
                        }
                        return;
                    }
                } else if (cameraInfo.facing == 1) {
                    closeCamera();
                    this.cameraFacing = 1;
                    this.cameraFacingIndex = i3;
                    openCamera(surfaceTexture, i, i2);
                    if (textView != null) {
                        textView.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ToastUtil.showToast(this.context, R.string.camera_nonsupport_front);
    }

    public void changeCameraFlash(SurfaceTexture surfaceTexture, int i, int i2) {
        Camera.Parameters parameters;
        if (!this.isSupportFlashCamera) {
            ToastUtil.showToast(this.context, R.string.camera_nonsupport_flash);
            return;
        }
        Camera camera = this.mCamera;
        if (camera == null || (parameters = camera.getParameters()) == null) {
            return;
        }
        int i3 = this.cameraFlash;
        if (i3 == 0) {
            parameters.setFlashMode("torch");
            i3 = 1;
        } else if (i3 == 1) {
            parameters.setFlashMode("off");
            i3 = 2;
        } else if (i3 == 2) {
            parameters.setFlashMode("auto");
            i3 = 0;
        }
        this.cameraFlash = i3;
        CameraUtils.setCameraFlash(this.context, i3);
        this.mCamera.setParameters(parameters);
    }

    public void takePhoto(Camera.PictureCallback pictureCallback) {
        Camera camera = this.mCamera;
        if (camera != null) {
            try {
                camera.takePicture(null, null, pictureCallback);
            } catch (Exception unused) {
                ToastUtil.showToast(this.context, R.string.talk_camera_failed);
            }
        }
    }

    public void startMediaRecord(String str) {
        Camera camera = this.mCamera;
        if (camera == null || this.mProfile == null) {
            return;
        }
        camera.unlock();
        if (this.mMediaRecorder == null) {
            this.mMediaRecorder = new MediaRecorder();
            if (isCameraFrontFacing()) {
                this.mMediaRecorder.setOrientationHint(270);
            } else {
                this.mMediaRecorder.setOrientationHint(90);
            }
        }
        this.mMediaRecorder.reset();
        this.mMediaRecorder.setCamera(this.mCamera);
        this.mMediaRecorder.setVideoSource(1);
        this.mMediaRecorder.setAudioSource(5);
        this.mMediaRecorder.setProfile(this.mProfile);
        this.mMediaRecorder.setOutputFile(str);
        try {
            this.mMediaRecorder.prepare();
            this.mMediaRecorder.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopMediaRecord() {
        this.cameraType = 0;
        stopRecorder();
        releaseMediaRecorder();
    }

    private void releaseMediaRecorder() {
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.reset();
                this.mMediaRecorder.release();
                this.mMediaRecorder = null;
                this.mCamera.lock();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void stopRecorder() {
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isSupportFrontCamera() {
        return this.isSupportFrontCamera;
    }

    public boolean isSupportFlashCamera() {
        return this.isSupportFlashCamera;
    }

    public boolean isCameraFrontFacing() {
        return this.cameraFacing == 1;
    }

    public void setCameraType(int i) {
        Camera.Parameters parameters;
        List<String> supportedFocusModes;
        this.cameraType = i;
        Camera camera = this.mCamera;
        if (camera == null || this.cameraFacing != 0 || (supportedFocusModes = (parameters = camera.getParameters()).getSupportedFocusModes()) == null) {
            return;
        }
        if (i == 0) {
            if (supportedFocusModes.contains("continuous-picture")) {
                parameters.setFocusMode("continuous-picture");
            }
        } else if (supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
        }
    }

    public int getCameraFlash() {
        return this.cameraFlash;
    }

    public int getCameraFacing() {
        return this.cameraFacing;
    }

    public void setPreviewCallback(Camera.PreviewCallback previewCallback) {
        this.previewCallback = previewCallback;
    }

    public void handleFocusMetering(float f, float f2) {
        Camera camera = this.mCamera;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        Camera.Size previewSize = parameters.getPreviewSize();
        Rect calculateTapArea = calculateTapArea(f, f2, 1.0f, previewSize);
        Rect calculateTapArea2 = calculateTapArea(f, f2, 1.5f, previewSize);
        this.mCamera.cancelAutoFocus();
        if (parameters.getMaxNumFocusAreas() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(calculateTapArea, 1000));
            parameters.setFocusAreas(arrayList);
        } else {
            Log.i("CameraManager", "focus areas not supported");
        }
        if (parameters.getMaxNumMeteringAreas() > 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Camera.Area(calculateTapArea2, 1000));
            parameters.setMeteringAreas(arrayList2);
        } else {
            Log.i("CameraManager", "metering areas not supported");
        }
        final String focusMode = parameters.getFocusMode();
        parameters.setFocusMode("auto");
        try {
            this.mCamera.setParameters(parameters);
            this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.xckj.base.Utils.camera.CameraManager.1
                @Override // android.hardware.Camera.AutoFocusCallback
                public void onAutoFocus(boolean z, Camera camera2) {
                    Camera.Parameters parameters2 = camera2.getParameters();
                    parameters2.setFocusMode(focusMode);
                    camera2.setParameters(parameters2);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Rect calculateTapArea(float f, float f2, float f3, Camera.Size size) {
        int intValue = Float.valueOf(f3 * 300.0f).intValue();
        int i = intValue / 2;
        int clamp = clamp(((int) ((f / size.width) - 1000.0f)) - i, -1000, 1000);
        int clamp2 = clamp(((int) ((f2 / size.height) - 1000.0f)) - i, -1000, 1000);
        RectF rectF = new RectF(clamp, clamp2, clamp + intValue, clamp2 + intValue);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }
}