package com.zkteco.android.biometric.core.device;

import android.content.Context;
import com.zkteco.android.biometric.core.exception.BiometricHandleException;
import java.util.Map;
import java.util.Random;

public class BiometricDevice implements ConfigurationInterface, BiometricInterface {
    protected Context context;
    protected TransportDevice transportDevice;
    protected TransportType transportType;
    protected String deviceTag = String.valueOf(new Random().nextInt());
    protected Object deviceLock = new Object();

    @Override // com.zkteco.android.biometric.core.device.BiometricInterface
    public void close(int i) throws BiometricHandleException {
    }

    @Override // com.zkteco.android.biometric.core.device.BiometricInterface
    public void destroy() {
    }

    @Override // com.zkteco.android.biometric.core.device.BiometricInterface
    public void open(int i) throws BiometricHandleException {
    }

    public BiometricDevice(Context context, TransportType transportType, Map<String, Object> map) {
        this.context = null;
        this.transportType = null;
        this.transportDevice = null;
        this.context = context;
        this.transportType = transportType;
        this.transportDevice = TransportManager.createTransportDevice(context, transportType);
        addParameters(map);
    }

    public TransportType getTransportType() {
        return this.transportType;
    }

    public String getDeviceTag() {
        return this.deviceTag;
    }

    @Override // com.zkteco.android.biometric.core.device.ConfigurationInterface
    public void addParameters(Map<String, Object> map) {
        this.transportDevice.addParameters(map);
    }

    @Override // com.zkteco.android.biometric.core.device.ConfigurationInterface
    public void addParameter(String str, Object obj) {
        this.transportDevice.addParameter(str, obj);
    }

    @Override // com.zkteco.android.biometric.core.device.ConfigurationInterface
    public void removeParameter(String str) {
        this.transportDevice.removeParameter(str);
    }

    @Override // com.zkteco.android.biometric.core.device.ConfigurationInterface
    public void clearParameters() {
        this.transportDevice.clearParameters();
    }
}