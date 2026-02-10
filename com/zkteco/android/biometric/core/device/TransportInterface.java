package com.zkteco.android.biometric.core.device;

import com.zkteco.android.biometric.core.exception.BiometricTransportException;

interface TransportInterface {
    void close(int i) throws BiometricTransportException;

    void control(int i, byte[] bArr, int i2, int i3) throws BiometricTransportException;

    void controlEx(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6, int i7) throws BiometricTransportException;

    void destroy();

    void free(int i) throws BiometricTransportException;

    Object getConnectionService();

    TransportType getType();

    int init() throws BiometricTransportException;

    boolean isConnectExcepted();

    void open(int i) throws BiometricTransportException;

    int read(int i, byte[] bArr, int i2, int i3) throws BiometricTransportException;

    void write(int i, byte[] bArr, int i2, int i3) throws BiometricTransportException;
}