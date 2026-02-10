package com.hyphenate;

public interface EMCallBack {

    /* compiled from: D8$$SyntheticClass */
    /* renamed from: com.hyphenate.EMCallBack$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onProgress(EMCallBack _this, int i, String str) {
        }
    }

    void onError(int i, String str);

    void onProgress(int i, String str);

    void onSuccess();
}