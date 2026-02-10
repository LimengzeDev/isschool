package com.telpo.ble;

import android.bluetooth.BluetoothDevice;

public interface IBluetoothOperationCallback {
    void onDeviceClose();

    void onDeviceConnect(BluetoothDevice bluetoothDevice);

    void onDeviceOpen();

    void onDeviceTemperatureReceive(float f);

    void onDeviceTemperatureWithCardIdReceive(String str, float f, String str2);

    void onDeviceTemperatureWithUserIdReceive(String str, float f, String str2);
}