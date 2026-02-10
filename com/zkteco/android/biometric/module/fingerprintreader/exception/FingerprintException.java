package com.zkteco.android.biometric.module.fingerprintreader.exception;

import com.zkteco.android.biometric.core.exception.BiometricHandleException;
import com.zkteco.android.biometric.module.fingerprintreader.FingerprintStatusCode;

public class FingerprintException extends BiometricHandleException {
    private static final String CAPTURE_FAILED = "Capture failed";
    private static final String CLOSE_FINGERVEIN_SENSOR_FAILED = "Close fingprint sensor failed";
    private static final String DECRYPT_FAILED = "Decrypt failed";
    private static final String DET_IMAGE_FAILED = "Get Image failed";
    private static final String GET_GPIO_FAILED = "Get GPIO failed";
    private static final String GET_IMAGE_FAILED = "Get Image failed";
    private static final String INIT_FPSERVICE_FAILED = "Initialize fingprint service failed";
    private static final String OPEN_FINGERVEIN_SENSOR_FAILED = "Open fingprint sensor failed";
    private static final String READ_EEPROM_FAILED = "Read Eeprom failed";
    private static final String SET_CORRECT_PARAMS_FAILED = "Set correct parameter failed";
    private static final String SET_GPIO_FAILED = "Set GPIO failed";
    private static final String START_CAPTURE_FV_THREAD_FAILED = "Start fingprint capture thread failed";
    private static final String STOP_CAPTURE_FV_THREAD_FAILED = "Stop fingprint capture thread failed";

    FingerprintException(String str, int i) {
        super(str, i);
    }

    FingerprintException(String str, int i, int i2) {
        super(str, i);
    }

    public static FingerprintException openFingerprintSensorFailed(int i) {
        return new FingerprintException(OPEN_FINGERVEIN_SENSOR_FAILED, FingerprintStatusCode.ERROR_OPEN_FP_FAILED, i);
    }

    public static FingerprintException closeFingerprintSensorFailed(int i) {
        return new FingerprintException(CLOSE_FINGERVEIN_SENSOR_FAILED, FingerprintStatusCode.ERROR_CLOSE_FP_FAILED, i);
    }

    public static FingerprintException GetGPIOFail(int i) {
        return new FingerprintException(GET_GPIO_FAILED, FingerprintStatusCode.ERROR_GET_GPIO_FAILED, i);
    }

    public static FingerprintException SetGPIOFail(int i) {
        return new FingerprintException(SET_GPIO_FAILED, FingerprintStatusCode.ERROR_SET_GPIO_FAILED, i);
    }

    public static FingerprintException ReadEepromFail(int i) {
        return new FingerprintException(READ_EEPROM_FAILED, FingerprintStatusCode.ERROR_READ_EEPROM_FAILED, i);
    }

    public static FingerprintException GetIMAGEFail(int i) {
        return new FingerprintException("Get Image failed", FingerprintStatusCode.ERROR_GET_MAGE_FAILED, i);
    }

    public static FingerprintException DetIMAGEFail(int i) {
        return new FingerprintException("Get Image failed", FingerprintStatusCode.ERROR_DET_MAGE_FAILED, i);
    }

    public static FingerprintException SetCorrectParamsFail(int i) {
        return new FingerprintException(SET_CORRECT_PARAMS_FAILED, FingerprintStatusCode.SET_CORRECT_PARAMS_FAIL, i);
    }

    public static FingerprintException CaptureFail(int i) {
        return new FingerprintException(CAPTURE_FAILED, FingerprintStatusCode.CAPTURE_FAIL, i);
    }

    public static FingerprintException DecryptFail(int i) {
        return new FingerprintException(DECRYPT_FAILED, FingerprintStatusCode.DECRYPT_FAIL, i);
    }

    public static FingerprintException startCaptureThreadFailed() {
        return new FingerprintException(START_CAPTURE_FV_THREAD_FAILED, FingerprintStatusCode.ERROR_START_FP_CAPTURE_THREAD_FAILED);
    }

    public static FingerprintException stopCaptureThreadFailed() {
        return new FingerprintException(STOP_CAPTURE_FV_THREAD_FAILED, FingerprintStatusCode.ERROR_STOP_FP_CAPTURE_THREAD_FAILED);
    }

    public static FingerprintException initFpServiceFailed(int i) {
        return new FingerprintException(INIT_FPSERVICE_FAILED, FingerprintStatusCode.ERROR_INIT_FP_SERVICE_FAILED, i);
    }
}