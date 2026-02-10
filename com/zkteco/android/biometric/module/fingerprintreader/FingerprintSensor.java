package com.zkteco.android.biometric.module.fingerprintreader;

import android.content.Context;
import com.neutral.netsdk.HCNetSDK;
import com.tencent.smtt.sdk.WebView;
import com.zkteco.android.biometric.core.device.BiometricDevice;
import com.zkteco.android.biometric.core.device.TransportType;
import com.zkteco.android.biometric.core.exception.BiometricTransportException;
import com.zkteco.android.biometric.core.utils.LogHelper;
import com.zkteco.android.biometric.module.fingerprintreader.exception.FingerprintException;
import com.zkteco.android.biometric.module.fingerprintreader.meta.DistortionParams;
import com.zkteco.android.biometric.module.fingerprintreader.meta.ExposureParams;
import com.zkteco.android.biometric.module.fingerprintreader.meta.FakeAntiData;
import com.zkteco.android.biometric.module.fingerprintreader.meta.FakeDectRectParams;
import com.zkteco.android.biometric.module.fingerprintreader.meta.LedParams;
import com.zkteco.android.biometric.module.fingerprintreader.meta.PerspAdjustParams;
import com.zkteco.android.biometric.util.SilkidService;
import com.zkteco.zkfinger.FingerprintService;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;
import org.MediaPlayer.PlayM4.Player;

public class FingerprintSensor extends BiometricDevice implements FingerprintInterface {
    static final int ANTI_FAKE = 50;
    static final int ANTI_FAKE_LEVEL_HIGH = 2;
    static final int ANTI_FAKE_LEVEL_LOW = 0;
    static final int ANTI_FAKE_LEVEL_MID = 1;
    static final int ANTI_FAKE_OFF = 0;
    static final int ANTI_FAKE_ON = 1;
    static final int BLOCK_SCORE_MIN = 10;
    static final int CLOSE_ALL_LED = 0;
    static final int CMD_CHECK_LIC = 243;
    static final int CMD_CLR_IMAGE = 235;
    static final int CMD_DET_IMAGE = 234;
    static final int CMD_GET_CMOS = 228;
    static final int CMD_GET_GPIO = 226;
    static final int CMD_GET_IIC = 233;
    static final int CMD_GET_IMAGE = 229;
    static final int CMD_GET_NVM = 231;
    static final int CMD_INIT = 224;
    static final int CMD_SET_CMOS = 227;
    static final int CMD_SET_GPIO = 225;
    static final int CMD_SET_IIC = 232;
    static final int CMD_SET_NVM = 230;
    static final int CMOS_HEIGHT = 1200;
    static final int CMOS_WIDTH = 1600;
    static final int DETECT_MODE = 3;
    static final int FAKE_FINGER = 0;
    static final int FAKE_MODE = 2;
    static final int GET_ANTI_FAKE = 64;
    static final int GET_VERSION = 85;
    static final int IDLE_MODE = 0;
    static final int IMAGE_DPI = 51;
    public static final String KEY_CAPTURE_LISTENER_PREFIX = "key.working.listener.";
    static final int MAIN_MODE = 1;
    static final int MAX_DATA_LENGTH = 16384;
    static final int MODE_CORRECT_IMAGE = 1;
    static final int MODE_ORIGIN_IMAGE = 0;
    static final int OPEN_FAKE_LED = 48;
    static final int OPEN_MAIN_LED = 15;
    static final int OUTPUT_MODE = 49;
    static final int POWER_MODE = 83;
    static final int QUALITY_LEVEL_HIGH = 300;
    static final int QUALITY_LEVEL_LOW = 100;
    static final int QUALITY_LEVEL_MIDDLE = 200;
    static final int REAL_FINGER = 1;
    static final int REG_LED = 21;
    static final int REG_STATE = 1;
    private static final int REQUEST_TYPE_IN = 192;
    private static final int REQUEST_TYPE_OUT = 64;
    private static final String SDK_Version = "2.1.1\t20170710";
    static final float SENSOR_BASE_DPI = 500.0f;
    static final int SENSOR_CAPTURE_MODE_AUTO = 0;
    static final int SENSOR_CAPTURE_MODE_STREAM = 1;
    static final int SENSOR_IMAGE_AREA_FULL = 1;
    static final int SENSOR_IMAGE_AREA_VALID = 0;
    static final int SENSOR_PARAM_CODE_IMAGE_ARE = 6;
    static final int SENSOR_PARAM_CODE_POWER_LOW = 1;
    static final int SILKID_DISTORTION_PARAM_ADDR = 0;
    static final int SILKID_DISTORTION_PARAM_LEN = 30;
    static final int SILKID_EXPOSURE_ADDR = 48;
    static final int SILKID_EXPOSURE_LEN = 12;
    static final int SILKID_FAKE_DETECT_RECT_ADDR = 106;
    static final int SILKID_FAKE_DETECT_RECT_LEN = 4;
    static final int SILKID_LED_ADDR = 112;
    static final int SILKID_LED_LEN = 10;
    static final int SILKID_PERSPECTIVE_PARAM_ADDR = 38;
    static final int SILKID_PERSPECTIVE_PARAM_LEN = 10;
    static final int TIME_OUT = 500;
    static final int USB_ENDPOINT_IN = 128;
    static final int USB_ENDPOINT_OUT = 0;
    static final int USB_RECIP_DEVICE = 0;
    static final int USB_RECIP_ENDPOINT = 2;
    static final int USB_RECIP_INTERFACE = 1;
    static final int USB_RECIP_OTHER = 3;
    static final int USB_TYPE_CLASS = 32;
    static final int USB_TYPE_RESERVED = 96;
    static final int USB_TYPE_STANDARD = 0;
    static final int USB_TYPE_VENDOR = 64;
    static final int WORK_MODE = 48;
    int MajorVer;
    int MinorVer;
    protected Object deviceLock;
    DeviceParams deviceParams;
    DistortionParams distortionParams;
    ExposureParams exposureParams;
    FakeDectRectParams fakeDectRect;
    private Map<String, FingerprintCaptureListener> fingerVeinCaptureListenerList;
    private int imageHeight;
    private int imageWidth;
    private String lastTempBase64;
    private int lastTempLen;
    LedParams ledCfg;
    int outputMode;
    PerspAdjustParams perspAdjustParams;
    private ZKFPCallBack zkfpCallBack;

    private int check_quality(int i, int i2) {
        return (i < 300 && i < 200 && i < 100) ? 0 : 1;
    }

    public String getSDK_Version() {
        return SDK_Version;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getFakeStatus() {
        return this.deviceParams.FingerFakeStatus;
    }

    public int getLastTempLen() {
        return this.lastTempLen;
    }

    public void setFakeFunOn(int i) {
        this.deviceParams.checkFakeFunOn = i;
    }

    public int getFakeFunOn() {
        return this.deviceParams.checkFakeFunOn;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLastTempLen(int i) {
        this.lastTempLen = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setLastTempBase64(String str) {
        this.lastTempBase64 = str;
    }

    public String getLastTempBase64() {
        return this.lastTempBase64;
    }

    public FingerprintSensor(Context context, TransportType transportType, Map<String, Object> map) {
        super(context, transportType, map);
        this.distortionParams = new DistortionParams();
        this.perspAdjustParams = new PerspAdjustParams();
        this.fakeDectRect = new FakeDectRectParams();
        this.ledCfg = new LedParams();
        this.deviceParams = new DeviceParams();
        this.exposureParams = new ExposureParams();
        this.deviceLock = new Object();
        this.zkfpCallBack = new ZKFPCallBack(this);
        this.imageWidth = 0;
        this.imageHeight = 0;
        this.lastTempLen = 0;
        this.lastTempBase64 = "";
        this.MajorVer = 0;
        this.MinorVer = 0;
        this.outputMode = 0;
        this.fingerVeinCaptureListenerList = new HashMap();
    }

    public Map<String, FingerprintCaptureListener> getFingerprintCaptureListenerList() {
        return this.fingerVeinCaptureListenerList;
    }

    @Override // com.zkteco.android.biometric.core.device.BiometricDevice, com.zkteco.android.biometric.core.device.BiometricInterface
    public void open(int i) throws FingerprintException {
        synchronized (this.deviceLock) {
            try {
                this.transportDevice.init();
                this.transportDevice.open(i);
                try {
                    this.transportDevice.controlEx(i, 64, 224, 0, 0, null, 0, 500);
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    byte[] bArr = new byte[2];
                    ZKFPI_GetGPIO(i, (byte) 85, bArr, 2);
                    LogHelper.i("major version=" + ((int) bArr[1]) + ",minor version=" + ((int) bArr[0]));
                    if (4 >= bArr[0] && 1 >= bArr[1]) {
                        this.outputMode = 0;
                    } else {
                        this.outputMode = 1;
                    }
                    ZKFPI_SetGPIO(i, 83, 1);
                    if (1 != InitCorrectParam(i)) {
                        this.transportDevice.close(i);
                        throw FingerprintException.SetCorrectParamsFail(0);
                    }
                    ZKFPI_SetGPIO(i, 6, 32769);
                    ZKFPI_SetGPIO(i, 7, 32769);
                    this.deviceParams.captureMode = 0;
                    this.deviceParams.imageArea = 0;
                    this.deviceParams.dpi = SENSOR_BASE_DPI;
                    SetLEDParameters(i);
                    SetExposureParameters(i);
                    this.imageWidth = this.distortionParams.getDstWidth();
                    this.imageHeight = this.distortionParams.getDstHeight();
                    FingerprintService.SetCallBack(this.zkfpCallBack);
                    int init = FingerprintService.init(new int[1]);
                    if (init != 0) {
                        LogHelper.e("Init zkfinger10 fail");
                        this.transportDevice.close(i);
                        throw FingerprintException.initFpServiceFailed(init);
                    }
                    byte[] bArr2 = new byte[128];
                    FingerprintService.setParameter(1, 30);
                    FingerprintService.version(bArr2);
                    PrintStream printStream = System.out;
                    printStream.println("version=" + new String(bArr2));
                    this.deviceParams.oriBuffer = new byte[this.distortionParams.getOrgWidth() * this.distortionParams.getOrgHeight()];
                    this.deviceParams.CorrectUniformBlack = new byte[this.distortionParams.getOrgWidth() * this.distortionParams.getOrgHeight()];
                    if (1 == this.outputMode) {
                        ZKFPI_SetGPIO(i, 50, this.deviceParams.checkFakeFunOn);
                        ZKFPI_SetGPIO(i, 49, 1);
                        if (this.deviceParams.captureMode == 0) {
                            ZKFPI_SetGPIO(i, 48, 3);
                        } else {
                            ZKFPI_SetGPIO(i, 48, 1);
                        }
                    } else {
                        if (this.deviceParams.captureMode == 0) {
                            ZKFPI_SetGPIO(i, 21, 0);
                        } else {
                            ZKFPI_SetGPIO(i, 21, 15);
                        }
                        ZKFPI_SetGPIO(i, 49, 0);
                    }
                } catch (BiometricTransportException e2) {
                    this.transportDevice.close(i);
                    throw FingerprintException.openFingerprintSensorFailed(e2.getInternalErrorCode());
                }
            } catch (BiometricTransportException e3) {
                LogHelper.e("Open fingerprint sensor " + i + " failed!Reason: " + e3.getMessage() + "Internal error code: " + e3.getErrorCode());
                throw FingerprintException.openFingerprintSensorFailed(e3.getInternalErrorCode());
            }
        }
    }

    @Override // com.zkteco.android.biometric.core.device.BiometricDevice, com.zkteco.android.biometric.core.device.BiometricInterface
    public void close(int i) throws FingerprintException {
        synchronized (this.deviceLock) {
            try {
                try {
                    if (1 == this.outputMode) {
                        try {
                            ZKFPI_SetGPIO(i, 48, 0);
                        } catch (FingerprintException unused) {
                        }
                    }
                    this.transportDevice.close(i);
                    this.transportDevice.free(i);
                    FreeCorrectParam();
                    FingerprintService.ResetCallBack(this.zkfpCallBack);
                    FingerprintService.close();
                } catch (BiometricTransportException e) {
                    LogHelper.e("Close fingerprint sensor " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                    throw FingerprintException.closeFingerprintSensorFailed(e.getInternalErrorCode());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.zkteco.android.biometric.module.fingerprintreader.FingerprintInterface
    public void setFingerprintCaptureListener(int i, FingerprintCaptureListener fingerprintCaptureListener) {
        Map<String, FingerprintCaptureListener> map = this.fingerVeinCaptureListenerList;
        map.put(KEY_CAPTURE_LISTENER_PREFIX + i, fingerprintCaptureListener);
    }

    @Override // com.zkteco.android.biometric.module.fingerprintreader.FingerprintInterface
    public void startCapture(int i) throws FingerprintException {
        synchronized (this.deviceLock) {
            if (i >= 0) {
                if (this.fingerVeinCaptureListenerList.size() > 0 && i < this.fingerVeinCaptureListenerList.size()) {
                    FingerprintCaptureThreadPool.start(this, i);
                    LogHelper.d("Start fingerprint capture thread " + i + " OK");
                }
            }
            LogHelper.e("Start fingerprint capture thread failed!");
            throw FingerprintException.startCaptureThreadFailed();
        }
    }

    @Override // com.zkteco.android.biometric.core.device.BiometricDevice, com.zkteco.android.biometric.core.device.BiometricInterface
    public void destroy() {
        synchronized (this.deviceLock) {
            FreeCorrectParam();
            FingerprintService.ResetCallBack(this.zkfpCallBack);
            FingerprintService.close();
            FingerprintCaptureThreadPool.destroy();
            this.fingerVeinCaptureListenerList.clear();
            this.transportDevice.destroy();
        }
    }

    @Override // com.zkteco.android.biometric.module.fingerprintreader.FingerprintInterface
    public void stopCapture(int i) throws FingerprintException {
        if (i >= 0 && this.fingerVeinCaptureListenerList.size() > 0 && i < this.fingerVeinCaptureListenerList.size()) {
            FingerprintCaptureThreadPool.cancel(this, i);
        } else {
            LogHelper.e("Stop fingerprint capture thread failed!");
            throw FingerprintException.stopCaptureThreadFailed();
        }
    }

    public void capture(int i, byte[] bArr) throws FingerprintException {
        try {
            DetectFinger(i, this.deviceParams.oriBuffer, this.imageWidth, this.imageHeight, this.deviceParams.captureMode);
            System.arraycopy(this.deviceParams.oriBuffer, 0, bArr, 0, this.imageWidth * this.imageHeight);
        } catch (FingerprintException e) {
            throw e;
        }
    }

    private void ZKFPI_GetGPIO(int i, byte b, byte[] bArr, int i2) throws FingerprintException {
        synchronized (this.deviceLock) {
            try {
                try {
                    this.transportDevice.controlEx(i, 192, 226, 0, b, bArr, i2, 500);
                } catch (BiometricTransportException e) {
                    LogHelper.e("Get GPIO " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                    throw FingerprintException.GetGPIOFail(e.getInternalErrorCode());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected int ZKFPI_CheckSensor(int i, int i2) {
        int i3 = -1;
        try {
            byte[] bArr = new byte[4];
            LogHelper.d("ZKFPI_CheckSensor code=" + i2);
            this.transportDevice.controlEx(i, 192, 243, (i2 >> 16) & Player.VOLUME_MAX, i2 & Player.VOLUME_MAX, bArr, 4, 500);
            i3 = (bArr[0] & 255) + ((bArr[1] << 8) & 65280) + ((bArr[2] << 16) & 16711680);
            return i3 + ((bArr[3] << 24) & WebView.NIGHT_MODE_COLOR);
        } catch (BiometricTransportException unused) {
            return i3;
        }
    }

    private void ZKFPI_WriteCamera(int i, int i2, int i3) {
        synchronized (this.deviceLock) {
            try {
                this.transportDevice.controlEx(i, 64, 227, i3, i2, null, 0, 500);
            } catch (BiometricTransportException e) {
                LogHelper.e("Set GPIO " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
            }
        }
    }

    private void ZKFPI_SetGPIO(int i, int i2, int i3) throws FingerprintException {
        synchronized (this.deviceLock) {
            try {
                try {
                    this.transportDevice.controlEx(i, 64, 225, i3, i2, null, 0, 500);
                } catch (BiometricTransportException e) {
                    LogHelper.e("Set GPIO " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                    throw FingerprintException.SetGPIOFail(e.getInternalErrorCode());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void ZKFPI_ReadEeprom(int i, byte b, byte[] bArr) throws FingerprintException {
        synchronized (this.deviceLock) {
            try {
                try {
                    this.transportDevice.controlEx(i, 192, 231, 0, b, bArr, 1, 500);
                } catch (BiometricTransportException e) {
                    LogHelper.e("read eepron " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                    throw FingerprintException.ReadEepromFail(e.getInternalErrorCode());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void ZKFPI_GetImage(int i, byte[] bArr, int i2) throws FingerprintException {
        synchronized (this.deviceLock) {
            try {
                this.transportDevice.controlEx(i, 64, 229, 0, 0, null, 0, 500);
                byte[] bArr2 = new byte[16384];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i2 - i3;
                    if (i4 > 16384) {
                        i4 = 16384;
                    }
                    if (this.transportDevice.read(i, bArr2, i4, 1000) <= 0) {
                        break;
                    }
                    System.arraycopy(bArr2, 0, bArr, i3, i4);
                    i3 += i4;
                }
                if (i3 <= 0) {
                    LogHelper.e("Get Image eepron " + i + " failed!Reason: Read Failed");
                    throw FingerprintException.DetIMAGEFail(FingerprintStatusCode.READ_DATA_FAIL);
                }
                LogHelper.i("ZKFPI_GetImage readsize =" + i3);
            } catch (BiometricTransportException e) {
                LogHelper.e("Get Image eepron " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                throw FingerprintException.GetIMAGEFail(e.getInternalErrorCode());
            }
        }
    }

    private void ZKFPI_DetImage(int i, byte[] bArr, int i2) throws FingerprintException {
        LogHelper.e("Det Image eepron " + i + "! -lock before--");
        synchronized (this.deviceLock) {
            try {
                byte[] bArr2 = new byte[1];
                LogHelper.e("Det Image eepron " + i + "! -in--");
                byte[] bArr3 = new byte[16384];
                this.transportDevice.controlEx(i, 192, 234, 0, 0, bArr2, 1, 500);
                LogHelper.e("Det Image eepron " + i + " ! -out--, status=" + ((int) bArr2[0]));
                if (1 != bArr2[0]) {
                    LogHelper.e("Det Image eepron " + i + " failed!Reason: Status =" + ((int) bArr2[0]));
                    throw FingerprintException.DetIMAGEFail(FingerprintStatusCode.ERROR_DET_MAGE_FAILED);
                }
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i2 - i3;
                    if (i4 > 16384) {
                        i4 = 16384;
                    }
                    byte[] bArr4 = bArr3;
                    if (this.transportDevice.read(i, bArr4, i4, 1000) <= 0) {
                        break;
                    }
                    System.arraycopy(bArr4, 0, bArr, i3, i4);
                    i3 += i4;
                    bArr3 = bArr4;
                }
                if (i3 <= 0) {
                    LogHelper.e("Det Image eepron " + i + " failed!Reason: Read Failed");
                    throw FingerprintException.DetIMAGEFail(FingerprintStatusCode.READ_DATA_FAIL);
                }
                LogHelper.i("ZKFPI_DetImage readsize =" + i3);
            } catch (BiometricTransportException e) {
                LogHelper.e("Det Image eepron " + i + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                throw FingerprintException.DetIMAGEFail(e.getInternalErrorCode());
            }
        }
    }

    private void ReadEEPROM(int i, int i2, int i3, byte[] bArr) throws FingerprintException {
        try {
            byte[] bArr2 = new byte[1];
            for (int i4 = 0; i4 < i3; i4++) {
                ZKFPI_ReadEeprom(i, (byte) (i2 + i4), bArr2);
                bArr[i4] = bArr2[0];
            }
        } catch (FingerprintException e) {
            LogHelper.e("ReadEEPROM FAIL");
            throw e;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class ZKFPCallBack implements FingerprintService.CBInterface {
        FingerprintSensor fingerVeinSensor;

        ZKFPCallBack(FingerprintSensor fingerprintSensor) {
            this.fingerVeinSensor = fingerprintSensor;
        }

        @Override // com.zkteco.zkfinger.FingerprintService.CBInterface
        public int CheckSensor(int i) {
            LogHelper.d("ZKFPCallBack checksensor, code=" + i);
            return this.fingerVeinSensor.ZKFPI_CheckSensor(0, i);
        }
    }

    private int GetDistortionParam(int i) {
        byte[] bArr = new byte[30];
        try {
            ReadEEPROM(i, 0, 30, bArr);
            this.distortionParams.unPacket(bArr);
            if (this.distortionParams.checkDataSum()) {
                this.deviceParams.invert = (this.distortionParams.getDstWidth() & 4096) >> 12;
                this.deviceParams.denoise = (this.distortionParams.getDstWidth() & 8192) >> 13;
                this.deviceParams.flip = (this.distortionParams.getDstWidth() & 16384) >> 14;
                this.deviceParams.mirror = (this.distortionParams.getDstWidth() & HCNetSDK.EXCEPTION_EXCHANGE) >> 15;
                DistortionParams distortionParams = this.distortionParams;
                distortionParams.setDstWidth(distortionParams.getDstWidth() & 4095);
                byte[] bArr2 = new byte[10];
                ReadEEPROM(i, 38, 10, bArr2);
                this.perspAdjustParams.unPacket(bArr2);
                return !this.perspAdjustParams.checkDataSum() ? 0 : 1;
            }
            return 0;
        } catch (FingerprintException unused) {
            return 0;
        }
    }

    private int GetFakeDetectRectInfo(int i) {
        byte[] bArr = new byte[4];
        try {
            ReadEEPROM(i, 106, 4, bArr);
            this.fakeDectRect.unPacket(bArr);
            return 1;
        } catch (FingerprintException unused) {
            return 0;
        }
    }

    private int GetLEDParameters(int i) {
        byte[] bArr = new byte[10];
        try {
            ReadEEPROM(i, 112, 10, bArr);
            this.ledCfg.unPacket(bArr);
            return this.ledCfg.checkDataSum() ? 1 : 0;
        } catch (FingerprintException unused) {
            return 0;
        }
    }

    private int SetLEDParameters(int i) throws FingerprintException {
        try {
            if (this.ledCfg.getMain1LED() > 0) {
                ZKFPI_SetGPIO(i, 0, (this.ledCfg.getMain1LED() << 8) + 1);
            }
            if (this.ledCfg.getMain2LED() > 0) {
                ZKFPI_SetGPIO(i, 1, (this.ledCfg.getMain2LED() << 8) + 1);
            }
            if (this.ledCfg.getSide1LED() > 0) {
                ZKFPI_SetGPIO(i, 2, (this.ledCfg.getSide1LED() << 8) + 1);
            }
            if (this.ledCfg.getSide2LED() > 0) {
                ZKFPI_SetGPIO(i, 3, (this.ledCfg.getSide2LED() << 8) + 1);
            }
            if (this.ledCfg.getAnti1LED() > 0) {
                ZKFPI_SetGPIO(i, 4, (this.ledCfg.getAnti1LED() << 8) + 1);
            }
            if (this.ledCfg.getAnti2LED() > 0) {
                ZKFPI_SetGPIO(i, 5, (this.ledCfg.getAnti2LED() << 8) + 1);
            }
        } catch (FingerprintException unused) {
        }
        return 1;
    }

    private int GetExposureParameters(int i) {
        byte[] bArr = new byte[12];
        try {
            ReadEEPROM(i, 48, 12, bArr);
            this.exposureParams.unPacket(bArr);
            return this.exposureParams.checkDataSum() ? 1 : 0;
        } catch (FingerprintException unused) {
            return 0;
        }
    }

    private int SetExposureParameters(int i) {
        int sensorExposure = this.exposureParams.getSensorExposure() & Player.VOLUME_MAX;
        if (this.exposureParams.getSensorRedGain() > 0) {
            ZKFPI_WriteCamera(i, -91, (byte) (this.exposureParams.getSensorRedGain() & 255));
            ZKFPI_WriteCamera(i, -90, (byte) (this.exposureParams.getSensorRedGain() & 255));
        }
        if (this.exposureParams.getSensorGreenGain1() > 0) {
            ZKFPI_WriteCamera(i, -93, (byte) (this.exposureParams.getSensorGreenGain1() & 255));
            ZKFPI_WriteCamera(i, -92, (byte) (this.exposureParams.getSensorGreenGain1() & 255));
        }
        if (this.exposureParams.getSensorGreenGain2() > 0) {
            ZKFPI_WriteCamera(i, -87, (byte) (this.exposureParams.getSensorGreenGain2() & 255));
            ZKFPI_WriteCamera(i, -86, (byte) (this.exposureParams.getSensorGreenGain2() & 255));
        }
        if (this.exposureParams.getSensorBlueGain() > 0) {
            ZKFPI_WriteCamera(i, -89, (byte) (this.exposureParams.getSensorBlueGain() & 255));
            ZKFPI_WriteCamera(i, -88, (byte) (this.exposureParams.getSensorBlueGain() & 255));
        }
        if (sensorExposure > 0) {
            ZKFPI_WriteCamera(i, 3, (byte) ((sensorExposure >> 8) & 255));
            ZKFPI_WriteCamera(i, 4, (byte) (sensorExposure & 255));
            return 1;
        }
        return 1;
    }

    private int InitCorrectParam(int i) {
        int i2;
        if (GetDistortionParam(i) < 1) {
            LogHelper.e("GetDistortionParam fail");
            return 0;
        } else if (GetFakeDetectRectInfo(i) < 1) {
            LogHelper.e("GetFakeDetectRectInfo fail");
            return 0;
        } else if (GetExposureParameters(i) < 1) {
            LogHelper.e("GetExposureParameters fail");
            return 0;
        } else if (GetLEDParameters(i) < 1) {
            LogHelper.e("GetLEDParameters fail");
            return 0;
        } else {
            if (this.outputMode == 0) {
                SilkidService.silkidAntiFakeInit(this.fakeDectRect.getStripe_Reference_Point_X(), this.fakeDectRect.getStripe_Reference_Point_Y());
                this.deviceParams.hCorrect = SilkidService.correctInit();
                SilkidService.correctQuality(this.deviceParams.hCorrect, this.deviceParams.correct_quality);
                SilkidService.correctPerspective(this.deviceParams.hCorrect, this.perspAdjustParams.getLeft(), this.perspAdjustParams.getTop(), this.perspAdjustParams.getRight(), this.perspAdjustParams.getBottom());
                SilkidService.correctOption(this.deviceParams.hCorrect, 1, this.deviceParams.denoise, 1, 0, 0, 0);
                SilkidService.correctSizeorigin(this.deviceParams.hCorrect, this.distortionParams.getOrgWidth(), this.distortionParams.getOrgHeight());
                SilkidService.correctGrid(this.deviceParams.hCorrect, this.distortionParams.getLeftTopX(), this.distortionParams.getLeftTopY(), this.distortionParams.getRightTopX(), this.distortionParams.getRightTopY(), this.distortionParams.getLeftBottomX(), this.distortionParams.getLeftBottomY(), this.distortionParams.getRightBottomX(), this.distortionParams.getRightBottomY());
                i2 = SilkidService.sizeTarget(this.deviceParams.hCorrect, this.distortionParams.getDstWidth(), this.distortionParams.getDstHeight());
            } else {
                i2 = 0;
            }
            return i2 == 0 ? 1 : 0;
        }
    }

    private int FreeCorrectParam() {
        if (this.outputMode == 0) {
            int correctFree = SilkidService.correctFree(this.deviceParams.hCorrect);
            SilkidService.silkidAntiFakeFree();
            return correctFree;
        }
        return 1;
    }

    private int UpdateTargetSize() {
        return ((this.deviceParams.hCorrect > 0L ? 1 : (this.deviceParams.hCorrect == 0L ? 0 : -1)) != 0 ? SilkidService.sizeTarget(this.deviceParams.hCorrect, this.distortionParams.getDstWidth(), this.distortionParams.getDstHeight()) : -1) == 0 ? 1 : 0;
    }

    private int CorrectFingerImage(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        int i4 = i2 * i3;
        if (i < i4) {
            return 0;
        }
        if (this.deviceParams.bUniform == 1) {
            SilkidService.correctUniform(this.deviceParams.hCorrect, this.deviceParams.CorrectUniformBlack, null);
        }
        if (SilkidService.correctImage(this.deviceParams.hCorrect, bArr, bArr2) >= 0) {
            return i4;
        }
        return 0;
    }

    private void DetectFinger(int i, byte[] bArr, int i2, int i3, int i4) throws FingerprintException {
        long j;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        byte[] bArr2;
        int i9;
        byte[] bArr3;
        byte[] bArr4;
        int i10;
        int i11;
        byte[] bArr5;
        int i12;
        String str;
        int i13;
        int i14;
        char c;
        int i15;
        char c2;
        byte[] bArr6;
        int i16;
        int i17 = i;
        byte[] bArr7 = bArr;
        int i18 = 1;
        try {
            byte[] bArr8 = {0};
            int i19 = 4;
            int[] iArr2 = new int[4];
            int i20 = i2 * i3;
            byte[] bArr9 = new byte[i20];
            int i21 = 2;
            if (this.deviceParams.AntiFakeLevel < 0 || this.deviceParams.AntiFakeLevel > 2) {
                j = 0;
                i5 = 0;
                i6 = 0;
                i7 = 2;
            } else {
                i7 = this.deviceParams.AntiFakeLevel;
                j = 0;
                i5 = 0;
                i6 = 0;
            }
            while (true) {
                if (i4 == 0) {
                    if (i18 == this.outputMode) {
                        ZKFPI_DetImage(i17, bArr7, i20);
                        if (this.deviceParams.checkFakeFunOn > 0) {
                            byte[] bArr10 = new byte[24];
                            FakeAntiData fakeAntiData = new FakeAntiData();
                            fakeAntiData.UnPacket(bArr10);
                            ZKFPI_GetGPIO(i17, (byte) 64, bArr10, 24);
                            this.deviceParams.FingerFakeStatus = -25;
                            this.deviceParams.FingerFakeStatus |= (((fakeAntiData.getStatus() & 63) >> i21) & i18) << i19;
                            DeviceParams deviceParams = this.deviceParams;
                            deviceParams.FingerFakeStatus = ((((fakeAntiData.getStatus() & 63) >> 3) & i18) << 3) | deviceParams.FingerFakeStatus;
                        }
                        iArr = iArr2;
                        i8 = i7;
                        bArr2 = bArr9;
                        i10 = i20;
                        i9 = i10;
                        bArr3 = bArr8;
                        bArr4 = bArr7;
                    } else {
                        if (i5 == 0) {
                            iArr = iArr2;
                            i8 = i7;
                            bArr4 = bArr7;
                            int i22 = i20;
                            bArr3 = bArr8;
                            int i23 = i6;
                            bArr2 = bArr9;
                            i9 = i22;
                            ZKFPI_GetGPIO(i17, (byte) 1, bArr3, 1);
                            if (bArr3[0] == 0) {
                                i10 = 0;
                                i11 = 0;
                            } else {
                                ZKFPI_SetGPIO(i17, 21, 15);
                                try {
                                    Thread.sleep(10L);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                this.deviceParams.FingerFakeStatus = 0;
                                j = System.currentTimeMillis();
                                i10 = i23;
                                i11 = 1;
                            }
                        } else if (i5 != i18) {
                            if (i5 == i21) {
                                if (this.deviceParams.checkFakeFunOn > 0) {
                                    ZKFPI_GetImage(i17, bArr7, 1920000);
                                    ZKFPI_SetGPIO(i17, 21, 15);
                                    if (SilkidService.silkidAntiFakeSetImage(bArr7, CMOS_WIDTH, CMOS_HEIGHT, 0) > 0) {
                                        int[] iArr3 = new int[i18];
                                        SilkidService.silkidAntiFakeGetStatus(iArr3, i7);
                                        this.deviceParams.FingerFakeStatus = iArr3[0];
                                        ZKFPI_GetImage(i17, bArr7, 1920000);
                                        int silkidComputeMainFIQ = SilkidService.silkidComputeMainFIQ(bArr7, CMOS_WIDTH, CMOS_HEIGHT);
                                        int check_quality = check_quality(silkidComputeMainFIQ, (int) (System.currentTimeMillis() - j));
                                        LogHelper.i("check_quality quality 2=" + silkidComputeMainFIQ + ",ret=" + check_quality);
                                        if (check_quality == 0) {
                                            this.deviceParams.FingerFakeStatus = 0;
                                        }
                                    }
                                }
                                iArr = iArr2;
                                i10 = i6;
                                i8 = i7;
                                bArr2 = bArr9;
                                i9 = i20;
                                i11 = 3;
                            } else if (i5 != 3) {
                                i12 = i5;
                                bArr5 = bArr8;
                                i15 = i6;
                                i8 = i7;
                                bArr6 = bArr9;
                                i16 = i20;
                                iArr = iArr2;
                                bArr2 = bArr6;
                                i9 = i16;
                                i10 = i15;
                                bArr4 = bArr7;
                                bArr3 = bArr5;
                                i11 = i12;
                            } else {
                                System.arraycopy(bArr9, 0, bArr7, 0, i6);
                                ZKFPI_SetGPIO(i17, 21, 0);
                                iArr = iArr2;
                                i10 = i6;
                                i8 = i7;
                                bArr2 = bArr9;
                                i9 = i20;
                                i11 = 0;
                            }
                            bArr3 = bArr8;
                            bArr4 = bArr7;
                        } else {
                            ZKFPI_GetImage(i17, bArr7, 1920000);
                            if (this.deviceParams.checkFakeFunOn > 0) {
                                try {
                                    bArr5 = bArr8;
                                    long j2 = this.deviceParams.hCorrect;
                                    int orgWidth = this.distortionParams.getOrgWidth();
                                    int orgHeight = this.distortionParams.getOrgHeight();
                                    int dstWidth = this.distortionParams.getDstWidth();
                                    int dstHeight = this.distortionParams.getDstHeight();
                                    i12 = i5;
                                    str = ",ret=";
                                    i13 = CMOS_HEIGHT;
                                    i14 = CMOS_WIDTH;
                                    c = 3;
                                    i15 = i6;
                                    i8 = i7;
                                    c2 = 2;
                                    bArr6 = bArr9;
                                    i16 = i20;
                                    SilkidService.silkidComputeMainFIQEx(j2, bArr, orgWidth, orgHeight, dstWidth, dstHeight, iArr2);
                                } catch (FingerprintException e2) {
                                    e = e2;
                                    i17 = i;
                                    LogHelper.e("DetectFinger " + i17 + " failed!Reason: " + e.getMessage() + "Internal error code: " + e.getErrorCode());
                                    throw FingerprintException.DetIMAGEFail(e.getInternalErrorCode());
                                }
                            } else {
                                i12 = i5;
                                bArr5 = bArr8;
                                str = ",ret=";
                                i15 = i6;
                                i8 = i7;
                                bArr6 = bArr9;
                                i16 = i20;
                                i13 = CMOS_HEIGHT;
                                i14 = CMOS_WIDTH;
                                c = 3;
                                c2 = 2;
                            }
                            int silkidComputeMainFIQ2 = SilkidService.silkidComputeMainFIQ(bArr7, i14, i13);
                            int check_quality2 = check_quality(silkidComputeMainFIQ2, (int) (System.currentTimeMillis() - j));
                            LogHelper.i("check_quality quality=" + silkidComputeMainFIQ2 + str + check_quality2);
                            LogHelper.i("std[0]:" + iArr2[0] + ",std[1]:" + iArr2[1] + ",std[2]:" + iArr2[c2] + ",std[3]:" + iArr2[c]);
                            if ((this.deviceParams.checkFakeFunOn > 0 && (iArr2[0] < 10 || iArr2[1] < 10 || iArr2[c2] < 10 || iArr2[c] < 10)) || check_quality2 != 1) {
                                if (((int) (System.currentTimeMillis() - j)) > 2000) {
                                    i17 = i;
                                    i11 = 0;
                                    ZKFPI_SetGPIO(i17, 21, 0);
                                    iArr = iArr2;
                                    bArr2 = bArr6;
                                    i9 = i16;
                                    bArr4 = bArr7;
                                    bArr3 = bArr5;
                                    i10 = 0;
                                } else {
                                    i17 = i;
                                    iArr = iArr2;
                                    bArr2 = bArr6;
                                    i9 = i16;
                                    i10 = i15;
                                    bArr4 = bArr7;
                                    bArr3 = bArr5;
                                    i11 = i12;
                                }
                            } else {
                                i17 = i;
                                this.deviceParams.lastNFIQ = silkidComputeMainFIQ2;
                                if (this.deviceParams.checkFakeFunOn > 0) {
                                    ZKFPI_SetGPIO(i17, 21, 48);
                                    SilkidService.silkidAntiFakeSetImage(bArr7, CMOS_WIDTH, i13, 1);
                                }
                                SilkidService.silkidBayerSmoothWithGreenOnly(bArr7, CMOS_WIDTH, i13);
                                iArr = iArr2;
                                bArr2 = bArr6;
                                i9 = i16;
                                bArr3 = bArr5;
                                bArr4 = bArr7;
                                i10 = CorrectFingerImage(bArr, bArr2, i9, i2, i3);
                                i11 = 2;
                            }
                        }
                        i5 = i11;
                    }
                } else {
                    int i24 = i5;
                    iArr = iArr2;
                    i8 = i7;
                    bArr2 = bArr9;
                    i9 = i20;
                    bArr3 = bArr8;
                    bArr4 = bArr7;
                    if (1 == this.outputMode) {
                        ZKFPI_GetImage(i17, bArr4, i9);
                        i10 = i9;
                        i5 = i24;
                    } else {
                        ZKFPI_GetImage(i17, bArr4, 1920000);
                        this.deviceParams.lastNFIQ = SilkidService.silkidComputeMainFIQ(bArr4, CMOS_WIDTH, CMOS_HEIGHT);
                        SilkidService.silkidBayerSmoothWithGreenOnly(bArr4, CMOS_WIDTH, CMOS_HEIGHT);
                        int CorrectFingerImage = CorrectFingerImage(bArr, bArr2, i9, i2, i3);
                        System.arraycopy(bArr2, 0, bArr4, 0, CorrectFingerImage);
                        i10 = CorrectFingerImage;
                        i5 = 0;
                    }
                }
                if (i5 <= 0) {
                    break;
                }
                iArr2 = iArr;
                bArr7 = bArr4;
                bArr8 = bArr3;
                i7 = i8;
                i19 = 4;
                i18 = 1;
                i21 = 2;
                i20 = i9;
                bArr9 = bArr2;
                i6 = i10;
            }
            if (i10 > 0) {
                return;
            }
            throw FingerprintException.GetIMAGEFail(FingerprintStatusCode.ERROR_GET_MAGE_FAILED);
        } catch (FingerprintException e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class DeviceParams {
        public int AntiFakeLevel;
        public int bUniform;
        public long hCorrect = 0;
        public int checkFakeFunOn = 0;
        public int FingerFakeStatus = -1;
        public int captureMode = 0;
        public int imageArea = 0;
        public float dpi = FingerprintSensor.SENSOR_BASE_DPI;
        public int correct_quality = 0;
        public int invert = 0;
        public int denoise = 0;
        public int flip = 0;
        public int mirror = 0;
        public byte[] oriBuffer = null;
        public byte[] CorrectUniformBlack = null;
        public int lastNFIQ = 0;

        DeviceParams() {
        }
    }
}