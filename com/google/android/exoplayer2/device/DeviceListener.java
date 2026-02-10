package com.google.android.exoplayer2.device;

@Deprecated
public interface DeviceListener {

    /* renamed from: com.google.android.exoplayer2.device.DeviceListener$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onDeviceInfoChanged(DeviceListener _this, DeviceInfo deviceInfo) {
        }

        public static void $default$onDeviceVolumeChanged(DeviceListener _this, int volume, boolean muted) {
        }
    }

    void onDeviceInfoChanged(DeviceInfo deviceInfo);

    void onDeviceVolumeChanged(int volume, boolean muted);
}