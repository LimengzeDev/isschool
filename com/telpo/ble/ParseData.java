package com.telpo.ble;

import android.bluetooth.BluetoothDevice;

public class ParseData {
    private String cardId;
    private BluetoothDevice device;
    private float temperature;
    private String time;

    public ParseData() {
    }

    public ParseData(String str, float f, String str2) {
        this.cardId = str;
        this.temperature = f;
        this.time = str2;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public String getCardId() {
        return this.cardId;
    }

    public void setCardId(String str) {
        this.cardId = str;
    }

    public float getTemperature() {
        return this.temperature;
    }

    public void setTemperature(float f) {
        this.temperature = f;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public void setDevice(BluetoothDevice bluetoothDevice) {
        this.device = bluetoothDevice;
    }
}