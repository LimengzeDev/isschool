package com.zkteco.android.biometric.core.device.usbscsi;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import com.zkteco.android.biometric.core.device.ParameterHelper;
import com.zkteco.android.biometric.core.device.TransportDevice;
import com.zkteco.android.biometric.core.device.TransportType;
import com.zkteco.android.biometric.core.device.usb.ZKUSBHOSTAPIService;
import com.zkteco.android.biometric.core.device.usbscsi.exception.USBSCSITransportException;
import com.zkteco.android.biometric.core.utils.LogHelper;
import com.zkteco.android.biometric.core.utils.ToolUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class USBSCSITransportDevice extends TransportDevice {
    private static final int INTERFACE_PROTOCOL = 80;
    private static final int INTERFACE_SUBCLASS = 6;
    static final int MAX_CTL_EXCEPT_CNT = 10;
    private List<UsbDevice> filterUSBDeviceList;
    private int mCtlExceptCnt;
    private UsbInterface mUsbInterface;
    private ZKUSBHOSTAPIService mZKUSBHOSTAPIService;
    private boolean mbConnectExcept;
    private List<USBSCSIHandler> usbHandlerList;

    public USBSCSITransportDevice(Context context) {
        super(context);
        this.usbHandlerList = new ArrayList();
        this.filterUSBDeviceList = new ArrayList();
        this.mbConnectExcept = false;
        this.mCtlExceptCnt = 0;
        this.mUsbInterface = null;
        this.mZKUSBHOSTAPIService = new ZKUSBHOSTAPIService();
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public int init() throws USBSCSITransportException {
        this.usbHandlerList.clear();
        this.filterUSBDeviceList.clear();
        filterUSBDevice();
        int countValidDevice = countValidDevice();
        if (countValidDevice > 0) {
            LogHelper.i("found " + countValidDevice + " devices");
            return countValidDevice;
        }
        throw USBSCSITransportException.initUSBDeviceFailed();
    }

    private void filterUSBDevice() {
        Map<String, UsbDevice> uSBDeviceList = USBSCSIHandler.getUSBDeviceList(this.context);
        int intValue = ((Integer) this.parameters.get(ParameterHelper.PARAM_KEY_VID)).intValue();
        int intValue2 = ((Integer) this.parameters.get(ParameterHelper.PARAM_KEY_PID)).intValue();
        for (UsbDevice usbDevice : uSBDeviceList.values()) {
            int vendorId = usbDevice.getVendorId();
            int productId = usbDevice.getProductId();
            if (vendorId == intValue && productId == intValue2) {
                this.filterUSBDeviceList.add(usbDevice);
                LogHelper.w("This usb device confirms with specific [VID=" + intValue + ", PID=" + intValue2 + "]\nDevice info: " + usbDevice.toString());
            } else {
                LogHelper.w("Those usb device don't confirm with specific [VID=" + intValue + ", PID=" + intValue2 + "]\nDevice info: " + usbDevice.toString());
            }
        }
    }

    public int countValidDevice() {
        return this.filterUSBDeviceList.size();
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void open(int i) throws USBSCSITransportException {
        if (i >= countValidDevice()) {
            LogHelper.e("Invalid usb device " + i + " !");
            throw USBSCSITransportException.openInvaliedUSBDevice();
        } else if (!startUSBHandler(i)) {
            throw USBSCSITransportException.openUSBDeviceFailed();
        }
    }

    private boolean startUSBHandler(int i) {
        UsbDevice usbDevice = this.filterUSBDeviceList.get(i);
        UsbDeviceConnection openDevice = USBSCSIHandler.getUsbManager(this.context).openDevice(usbDevice);
        if (openDevice == null) {
            LogHelper.e("Open usb device " + i + " failed because of USBDeviceConnection is null!");
            return false;
        }
        USBSCSIHandler uSBSCSIHandler = new USBSCSIHandler(this.context);
        if (usbDevice.getInterfaceCount() <= 0) {
            LogHelper.e("Opening device " + i + " failed because of getInterfaceCount <= 0!");
            return false;
        }
        int interfaceCount = usbDevice.getInterfaceCount();
        for (int i2 = 0; i2 < interfaceCount; i2++) {
            UsbInterface usbInterface = usbDevice.getInterface(i2);
            LogHelper.i("found usb interface: " + usbInterface);
            if (usbInterface.getInterfaceClass() != 8 || usbInterface.getInterfaceSubclass() != 6 || usbInterface.getInterfaceProtocol() != 80) {
                LogHelper.w("device interface not suitable!");
            } else {
                int endpointCount = usbInterface.getEndpointCount();
                if (endpointCount != 2) {
                    LogHelper.w("inteface endpoint count != 2");
                }
                UsbEndpoint usbEndpoint = null;
                UsbEndpoint usbEndpoint2 = null;
                for (int i3 = 0; i3 < endpointCount; i3++) {
                    UsbEndpoint endpoint = usbInterface.getEndpoint(i3);
                    if (endpoint.getType() == 2) {
                        if (endpoint.getDirection() == 0) {
                            usbEndpoint2 = endpoint;
                        } else {
                            usbEndpoint = endpoint;
                        }
                    }
                }
                LogHelper.w("inteface inEndpoint:" + usbEndpoint + ",outEndpoint:" + usbEndpoint2);
                if (usbEndpoint2 != null && usbEndpoint != null) {
                    uSBSCSIHandler.setInEndpoint(usbEndpoint);
                    uSBSCSIHandler.setOutEndpoint(usbEndpoint2);
                    this.mZKUSBHOSTAPIService.setInEndpoint(uSBSCSIHandler.getInEndpoint());
                    this.mZKUSBHOSTAPIService.setOutEndpoint(uSBSCSIHandler.getOutEndpoint());
                    this.mZKUSBHOSTAPIService.setUSBDevConn(openDevice);
                    this.mUsbInterface = usbInterface;
                }
            }
        }
        if (uSBSCSIHandler.getInEndpoint() == null || uSBSCSIHandler.getOutEndpoint() == null) {
            LogHelper.e("Opening device " + i + " failed because of start USBHandler failed!");
            return false;
        }
        openDevice.claimInterface(this.mUsbInterface, true);
        uSBSCSIHandler.setUsbDeviceConnection(openDevice);
        USBSCSIHandler.setCurrentDeviceIndex(i);
        this.usbHandlerList.add(i, uSBSCSIHandler);
        LogHelper.i("Open usb device " + i + " OK");
        return true;
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void control(int i, byte[] bArr, int i2, int i3) throws USBSCSITransportException {
        LogHelper.d("Start control USB device " + i);
        if (this.usbHandlerList.size() <= 0 || this.usbHandlerList.get(i) == null) {
            throw USBSCSITransportException.operateInvalidUSBDevice();
        }
        if (!isValidBufferLength(bArr, i2)) {
            throw USBSCSITransportException.invalidBufferLength();
        }
        if (bArr != null && bArr.length > 0) {
            ToolUtils.outputHexString(bArr);
        }
        int control = this.usbHandlerList.get(i).control(bArr, i2, i3);
        if (control < 0) {
            int i4 = this.mCtlExceptCnt;
            this.mCtlExceptCnt = i4 + 1;
            if (i4 > 10) {
                this.mbConnectExcept = true;
            }
            LogHelper.e("Control USB device " + i + " failed!\nAndroid UsbDeviceConnection return ret is" + control);
            throw USBSCSITransportException.controlUSBDeviceFailed(control);
        }
        this.mbConnectExcept = false;
        this.mCtlExceptCnt = 0;
    }

    public void control(byte[] bArr, int i, int i2) throws USBSCSITransportException {
        control(USBSCSIHandler.getCurrentDeviceIndex(), bArr, i, i2);
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void controlEx(int i, int i2, int i3, int i4, int i5, byte[] bArr, int i6, int i7) throws USBSCSITransportException {
        LogHelper.d("Start control USB device Extension" + i);
        if (this.usbHandlerList.size() <= 0 || this.usbHandlerList.get(i) == null) {
            throw USBSCSITransportException.operateInvalidUSBDevice();
        }
        if (!isValidBufferLength(bArr, i6)) {
            throw USBSCSITransportException.invalidBufferLength();
        }
        if (bArr != null && bArr.length > 0) {
            ToolUtils.outputHexString(bArr);
        }
        int control = this.usbHandlerList.get(i).control(i2, i3, i4, i5, bArr, i6, i7);
        if (control < 0) {
            int i8 = this.mCtlExceptCnt;
            this.mCtlExceptCnt = i8 + 1;
            if (i8 > 10) {
                this.mbConnectExcept = true;
            }
            LogHelper.e("Control USB device " + i + " failed!\nAndroid UsbDeviceConnection return ret is" + control);
            throw USBSCSITransportException.controlUSBDeviceFailed(control);
        }
        this.mbConnectExcept = false;
        this.mCtlExceptCnt = 0;
    }

    public void controlEx(int i, int i2, int i3, int i4, byte[] bArr, int i5, int i6) throws USBSCSITransportException {
        controlEx(USBSCSIHandler.getCurrentDeviceIndex(), i, i2, i3, i4, bArr, i5, i6);
    }

    private boolean isValidBufferLength(byte[] bArr, int i) throws USBSCSITransportException {
        if (bArr == null || bArr.length >= i) {
            return true;
        }
        LogHelper.e("Buffer length is less than specified length!");
        return false;
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public int read(int i, byte[] bArr, int i2, int i3) throws USBSCSITransportException {
        int read;
        LogHelper.d("Start read USB device " + i + ",length=" + i2);
        if (this.usbHandlerList.size() <= 0 || this.usbHandlerList.get(i) == null) {
            throw USBSCSITransportException.operateInvalidUSBDevice();
        }
        if (!isValidBufferLength(bArr, i2)) {
            throw USBSCSITransportException.invalidBufferLength();
        }
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            read = this.usbHandlerList.get(i).read(bArr, i2, i3);
            if (read > 0 || System.currentTimeMillis() - currentTimeMillis >= i3) {
                break;
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (read == -1) {
            LogHelper.w("Read USB device " + i + " timout!");
            return 0;
        } else if (read <= 0) {
            LogHelper.e("Read USB device " + i + " failed!Android UsbDeviceConnection return ret is " + read);
            return 0;
        } else {
            ToolUtils.outputHexString(bArr);
            return read;
        }
    }

    public int read(byte[] bArr, int i, int i2) throws USBSCSITransportException {
        return read(USBSCSIHandler.getCurrentDeviceIndex(), bArr, i, i2);
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void write(int i, byte[] bArr, int i2, int i3) throws USBSCSITransportException {
        LogHelper.d("Start write USB device " + i);
        if (this.usbHandlerList.size() <= 0 || this.usbHandlerList.get(i) == null) {
            throw USBSCSITransportException.operateInvalidUSBDevice();
        }
        if (!isValidBufferLength(bArr, i2)) {
            throw USBSCSITransportException.invalidBufferLength();
        }
        ToolUtils.outputHexString(bArr);
        int write = this.usbHandlerList.get(i).write(bArr, i2, i3);
        if (write > 0) {
            return;
        }
        LogHelper.e("Write USB device " + i + " failed!\nAndroid UsbDeviceConnection return ret is " + write);
        throw USBSCSITransportException.writeUSBDeviceFailed(write);
    }

    public void write(byte[] bArr, int i, int i2) throws USBSCSITransportException {
        write(USBSCSIHandler.getCurrentDeviceIndex(), bArr, i, i2);
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void close(int i) throws USBSCSITransportException {
        if (this.usbHandlerList.size() > 0) {
            try {
                this.usbHandlerList.get(i).close();
                return;
            } catch (IndexOutOfBoundsException unused) {
                LogHelper.e("Invalid index to close! Your invalid index is " + i);
                throw USBSCSITransportException.closeUSBTransportException(-9);
            }
        }
        LogHelper.w("No any working USB device, don't need to close");
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void free(int i) throws USBSCSITransportException {
        if (this.usbHandlerList.size() > 0) {
            try {
                this.usbHandlerList.remove(i);
                return;
            } catch (IndexOutOfBoundsException unused) {
                LogHelper.e("Invalid index to free! Your invalid index is " + i);
                throw USBSCSITransportException.freeUSBDeviceFailed(-10);
            }
        }
        LogHelper.w("No any working USB device, don't need to free");
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public void destroy() {
        if (this.usbHandlerList.size() > 0) {
            for (USBSCSIHandler uSBSCSIHandler : this.usbHandlerList) {
                uSBSCSIHandler.close();
            }
            this.usbHandlerList.clear();
        }
        USBSCSIHandler.reset();
        this.filterUSBDeviceList.clear();
        this.parameters = null;
        this.context = null;
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public TransportType getType() {
        return TransportType.USB;
    }

    @Override // com.zkteco.android.biometric.core.device.TransportInterface
    public Object getConnectionService() {
        return this.mZKUSBHOSTAPIService;
    }

    @Override // com.zkteco.android.biometric.core.device.TransportDevice, com.zkteco.android.biometric.core.device.TransportInterface
    public boolean isConnectExcepted() {
        return this.mbConnectExcept;
    }
}