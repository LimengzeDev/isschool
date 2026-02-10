package com.hyphenate;

public interface EMConnectionListener {

    /* compiled from: D8$$SyntheticClass */
    /* renamed from: com.hyphenate.EMConnectionListener$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onLogout(EMConnectionListener _this, int i) {
        }

        public static void $default$onTokenExpired(EMConnectionListener _this) {
        }

        public static void $default$onTokenWillExpire(EMConnectionListener _this) {
        }
    }

    void onConnected();

    void onDisconnected(int i);

    void onLogout(int i);

    void onTokenExpired();

    void onTokenWillExpire();
}