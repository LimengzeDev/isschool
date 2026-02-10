package com.tencent.tbs.one;

import java.util.Map;

public interface TBSOneEventEmitter {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum UnloadedBehavior {
        IGNORE,
        LOAD,
        INSTALL
    }

    void emit(UnloadedBehavior unloadedBehavior, String str, String str2, String str3, Map<String, Object> map);

    void emit(String str, Map<String, Object> map);
}