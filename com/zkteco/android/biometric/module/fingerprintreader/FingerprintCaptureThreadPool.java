package com.zkteco.android.biometric.module.fingerprintreader;

import com.zkteco.android.biometric.core.utils.LogHelper;
import java.util.HashMap;
import java.util.Map;

class FingerprintCaptureThreadPool {
    private static Map<String, FingerprintCaptureThread> fingerprintCaptureThreadMap = new HashMap();

    FingerprintCaptureThreadPool() {
    }

    public static void start(FingerprintSensor fingerprintSensor, int i) {
        String buildKey = buildKey(fingerprintSensor, i);
        if (fingerprintCaptureThreadMap.get(buildKey) == null) {
            FingerprintCaptureThread fingerprintCaptureThread = new FingerprintCaptureThread(fingerprintSensor, i);
            new Thread(fingerprintCaptureThread).start();
            fingerprintCaptureThreadMap.put(buildKey, fingerprintCaptureThread);
            return;
        }
        LogHelper.w(buildKey + " is already running, you don't need to start it once more");
    }

    private static String buildKey(FingerprintSensor fingerprintSensor, int i) {
        return fingerprintSensor.getTransportType() + "." + FingerprintSensor.class.getCanonicalName() + "." + i + "_" + fingerprintSensor.getDeviceTag();
    }

    public static void destroy() {
        for (FingerprintCaptureThread fingerprintCaptureThread : fingerprintCaptureThreadMap.values()) {
            fingerprintCaptureThread.cancel();
        }
        fingerprintCaptureThreadMap.clear();
    }

    public static void cancel(FingerprintSensor fingerprintSensor, int i) {
        String buildKey = buildKey(fingerprintSensor, i);
        FingerprintCaptureThread fingerprintCaptureThread = fingerprintCaptureThreadMap.get(buildKey);
        if (fingerprintCaptureThread != null) {
            fingerprintCaptureThread.cancel();
            fingerprintCaptureThreadMap.remove(buildKey);
            return;
        }
        LogHelper.w(buildKey + " is already cancelled or never running");
    }
}