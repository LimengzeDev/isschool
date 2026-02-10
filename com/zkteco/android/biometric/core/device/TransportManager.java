package com.zkteco.android.biometric.core.device;

import android.content.Context;
import com.zkteco.android.biometric.core.device.bluetooth.BHTTransportDevice;
import com.zkteco.android.biometric.core.device.serialport.SerialPortTransportDevice;
import com.zkteco.android.biometric.core.device.usb.USBTransportDevice;
import com.zkteco.android.biometric.core.device.usbscsi.USBSCSITransportDevice;

public class TransportManager {

    /* renamed from: com.zkteco.android.biometric.core.device.TransportManager$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zkteco$android$biometric$core$device$TransportType;

        static {
            int[] iArr = new int[TransportType.values().length];
            $SwitchMap$com$zkteco$android$biometric$core$device$TransportType = iArr;
            try {
                iArr[TransportType.USB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zkteco$android$biometric$core$device$TransportType[TransportType.BLUETOOTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zkteco$android$biometric$core$device$TransportType[TransportType.SERIALPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$zkteco$android$biometric$core$device$TransportType[TransportType.USBSCSI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static TransportDevice createTransportDevice(Context context, TransportType transportType) {
        TransportDevice uSBTransportDevice;
        int i = AnonymousClass1.$SwitchMap$com$zkteco$android$biometric$core$device$TransportType[transportType.ordinal()];
        if (i == 1) {
            uSBTransportDevice = new USBTransportDevice(context);
        } else if (i == 2) {
            uSBTransportDevice = new BHTTransportDevice(context);
        } else if (i == 3) {
            uSBTransportDevice = new SerialPortTransportDevice(context);
        } else if (i != 4) {
            return null;
        } else {
            uSBTransportDevice = new USBSCSITransportDevice(context);
        }
        return uSBTransportDevice;
    }
}