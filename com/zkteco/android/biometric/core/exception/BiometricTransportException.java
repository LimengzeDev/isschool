package com.zkteco.android.biometric.core.exception;

public class BiometricTransportException extends BaseBiometricException {
    @Override // com.zkteco.android.biometric.core.exception.BaseBiometricException
    public /* bridge */ /* synthetic */ int getErrorCode() {
        return super.getErrorCode();
    }

    @Override // com.zkteco.android.biometric.core.exception.BaseBiometricException
    public /* bridge */ /* synthetic */ int getInternalErrorCode() {
        return super.getInternalErrorCode();
    }

    public BiometricTransportException(String str, int i) {
        super(str, i);
    }

    public BiometricTransportException(String str, int i, int i2) {
        super(str, i, i2);
    }
}