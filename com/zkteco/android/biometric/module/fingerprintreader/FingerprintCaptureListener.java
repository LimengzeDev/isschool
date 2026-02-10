package com.zkteco.android.biometric.module.fingerprintreader;

import com.zkteco.android.biometric.module.fingerprintreader.exception.FingerprintException;

public interface FingerprintCaptureListener {
    void captureError(FingerprintException fingerprintException);

    void captureOK(byte[] bArr);

    void extractError(int i);

    void extractOK(byte[] bArr);
}