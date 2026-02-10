package com.zkteco.android.biometric.core.device.usb;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbManager;
import com.neutral.netsdk.SDKError;
import com.zkteco.android.biometric.core.utils.LogHelper;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
public class USBHandler {
    private static final int DEFAULT_DEVICE_INDEX = -1;
    protected static final int USB_RECIP_DEVICE = 0;
    protected static final int USB_RECIP_ENDPOINT = 2;
    protected static final int USB_RECIP_INTERFACE = 1;
    protected static final int USB_RECIP_OTHER = 3;
    protected static final int USB_TYPE_CLASS = 32;
    protected static final int USB_TYPE_RESERVED = 96;
    protected static final int USB_TYPE_STANDARD = 0;
    protected static final int USB_TYPE_VENDOR = 64;
    private static int currentDeviceIndex = -1;
    private static Map<String, UsbDevice> usbDeviceList;
    private static UsbManager usbManager;
    private Context context;
    private UsbDeviceConnection usbDeviceConnection = null;
    private UsbEndpoint inEndpoint = null;
    private UsbEndpoint outEndpoint = null;

    public USBHandler(Context context) {
        this.context = context;
    }

    public static void reset() {
        currentDeviceIndex = -1;
        usbDeviceList = null;
        usbManager = null;
    }

    public static int getCurrentDeviceIndex() {
        return currentDeviceIndex;
    }

    public static void setCurrentDeviceIndex(int i) {
        currentDeviceIndex = i;
    }

    public static UsbManager getUsbManager(Context context) {
        if (usbManager == null) {
            usbManager = (UsbManager) context.getSystemService("usb");
        }
        return usbManager;
    }

    public static Map<String, UsbDevice> getUSBDeviceList(Context context) {
        if (getUsbManager(context) != null) {
            usbDeviceList = usbManager.getDeviceList();
        } else {
            LogHelper.e("Get USBDeviceList failed because of USBManager is null!");
        }
        return usbDeviceList;
    }

    public UsbDeviceConnection getUsbDeviceConnection() {
        return this.usbDeviceConnection;
    }

    public void setUsbDeviceConnection(UsbDeviceConnection usbDeviceConnection) {
        this.usbDeviceConnection = usbDeviceConnection;
    }

    public UsbEndpoint getInEndpoint() {
        return this.inEndpoint;
    }

    public void setInEndpoint(UsbEndpoint usbEndpoint) {
        this.inEndpoint = usbEndpoint;
    }

    public UsbEndpoint getOutEndpoint() {
        return this.outEndpoint;
    }

    public void setOutEndpoint(UsbEndpoint usbEndpoint) {
        this.outEndpoint = usbEndpoint;
    }

    public int control(int i, int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        return this.usbDeviceConnection.controlTransfer(i, i2, i3, i4, bArr, i5, i6);
    }

    public int control(byte[] bArr, int i, int i2) {
        return control(64, SDKError.NET_DVR_ERROR_DEVICE_NOT_ACTIVATED, 0, 0, bArr, i, i2);
    }

    public int read(byte[] bArr, int i, int i2) {
        return this.usbDeviceConnection.bulkTransfer(this.inEndpoint, bArr, i, i2);
    }

    public int write(byte[] bArr, int i, int i2) {
        return this.usbDeviceConnection.bulkTransfer(this.outEndpoint, bArr, i, i2);
    }

    public void close() {
        this.usbDeviceConnection.close();
    }
}